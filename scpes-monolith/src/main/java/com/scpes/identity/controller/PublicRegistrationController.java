package com.scpes.identity.controller;

import com.scpes.identity.dto.RecruiterRegisterRequest;
import com.scpes.identity.dto.RegisterRequest;
import com.scpes.identity.dto.StudentRegisterRequest;
import com.scpes.identity.dto.TokenResponse;
import com.scpes.identity.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * Public unauthenticated registration controller allowing seamless sign-ups
 * at /register, /signup, etc. without requiring any authorization tokens.
 */
@RestController
@RequiredArgsConstructor
public class PublicRegistrationController {
    private final AuthService authService;

    @PostMapping(value = {"/register", "/signup"})
    public TokenResponse register(@Valid @RequestBody RegisterRequest req) {
        return authService.register(req);
    }

    @PostMapping(value = {"/register/student", "/register-student"})
    public TokenResponse registerStudent(@Valid @RequestBody StudentRegisterRequest req) {
        return authService.registerStudent(req);
    }

    @PostMapping(value = {"/register/recruiter", "/register-recruiter"})
    public TokenResponse registerRecruiter(@Valid @RequestBody RecruiterRegisterRequest req) {
        return authService.registerRecruiter(req);
    }
}
