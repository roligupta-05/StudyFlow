package com.academic.studyflow;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpSession;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StudyflowApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void servesFrontendFromStaticResources() throws Exception {
        mockMvc.perform(get("/index.html"))
            .andExpect(status().isOk())
            .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML))
            .andExpect(content().string(Matchers.containsString("StudyFlow")));
    }

    @Test
    void taskDataIsIsolatedBetweenRegisteredUsers() throws Exception {
        MvcResult csrfResult = mockMvc.perform(get("/api/auth/csrf"))
            .andExpect(status().isOk())
            .andReturn();
        JsonNode csrf = objectMapper.readTree(csrfResult.getResponse().getContentAsString());
        Cookie csrfCookie = csrfResult.getResponse().getCookie("XSRF-TOKEN");
        assertNotNull(csrfCookie);

        String csrfValue = csrf.get("token").asText();
        String emailOne = "student-one-" + UUID.randomUUID() + "@studyflow.test";
        MvcResult firstRegistration = register(emailOne, csrfCookie, csrfValue);
        HttpSession firstSession = firstRegistration.getRequest().getSession(false);
        assertNotNull(firstSession);

        mockMvc.perform(get("/api/tasks").session((org.springframework.mock.web.MockHttpSession) firstSession))
            .andExpect(status().isOk())
            .andExpect(content().json("[]"));

        MvcResult createdTask = mockMvc.perform(post("/api/tasks")
                .session((org.springframework.mock.web.MockHttpSession) firstSession)
                .cookie(csrfCookie)
                .header("X-XSRF-TOKEN", csrfValue)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "title": "Project milestone",
                      "subject": "Software Engineering",
                      "description": "",
                      "dueDate": "2026-12-01",
                      "priority": "High",
                      "status": "Pending"
                    }
                    """))
            .andExpect(status().isCreated())
            .andReturn();
        String taskId = objectMapper.readTree(createdTask.getResponse().getContentAsString())
            .get("taskId").asText();

        String emailTwo = "student-two-" + UUID.randomUUID() + "@studyflow.test";
        MvcResult secondRegistration = register(emailTwo, csrfCookie, csrfValue);
        HttpSession secondSession = secondRegistration.getRequest().getSession(false);
        assertNotNull(secondSession);

        mockMvc.perform(get("/api/tasks").session((org.springframework.mock.web.MockHttpSession) secondSession))
            .andExpect(status().isOk())
            .andExpect(content().json("[]"));

        mockMvc.perform(delete("/api/tasks/{taskId}", taskId)
                .session((org.springframework.mock.web.MockHttpSession) secondSession)
                .cookie(csrfCookie)
                .header("X-XSRF-TOKEN", csrfValue))
            .andExpect(status().isNotFound());

        mockMvc.perform(get("/api/tasks").session((org.springframework.mock.web.MockHttpSession) firstSession))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].taskId").value(taskId));
    }

    private MvcResult register(String email, Cookie csrfCookie, String csrfValue) throws Exception {
        return mockMvc.perform(post("/api/auth/register")
                .cookie(csrfCookie)
                .header("X-XSRF-TOKEN", csrfValue)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new RegisterPayload("StudyFlow Student", email, "study123"))))
            .andExpect(status().isOk())
            .andReturn();
    }

    private record RegisterPayload(String name, String email, String password) {
    }
}
