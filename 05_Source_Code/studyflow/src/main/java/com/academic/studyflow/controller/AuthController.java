package com.academic.studyflow.controller;

import com.academic.studyflow.dto.LoginRequest;
import com.academic.studyflow.dto.RegisterRequest;
import com.academic.studyflow.dto.UserResponse;
import com.academic.studyflow.model.User;
import com.academic.studyflow.service.ApiException;
import com.academic.studyflow.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/csrf")
    public CsrfToken csrfToken(CsrfToken csrfToken) {
        return csrfToken;
    }

    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody RegisterRequest request,
                                 HttpServletRequest servletRequest) {
        return establishSession(authService.register(request), servletRequest);
    }

    @PostMapping("/login")
    public UserResponse login(@Valid @RequestBody LoginRequest request,
                              HttpServletRequest servletRequest) {
        return establishSession(authService.authenticate(request), servletRequest);
    }

    @PostMapping("/demo")
    public UserResponse demo(HttpServletRequest servletRequest) {
        return establishSession(authService.demoAccount(), servletRequest);
    }

    @GetMapping("/me")
    public UserResponse currentUser(HttpSession session) {
        return UserResponse.from(authService.findById(sessionUserId(session)));
    }

    @PostMapping("/logout")
    public void logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
    }

    private UserResponse establishSession(User user, HttpServletRequest request) {
        HttpSession existingSession = request.getSession(false);
        if (existingSession != null) {
            request.changeSessionId();
        }
        request.getSession(true).setAttribute(AuthService.SESSION_USER_ID, user.getUserId());
        return UserResponse.from(user);
    }

    public static String sessionUserId(HttpSession session) {
        Object userId = session.getAttribute(AuthService.SESSION_USER_ID);
        if (!(userId instanceof String id)) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Please sign in to continue.");
        }
        return id;
    }
}
