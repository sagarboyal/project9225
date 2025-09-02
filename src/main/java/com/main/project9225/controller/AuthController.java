package com.main.project9225.controller;

import com.main.project9225.payload.auth.SignInRequest;
import com.main.project9225.payload.tenant.TenantRequest;
import com.main.project9225.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/public/sign-in")
    public ResponseEntity<?> authenticateUser(@RequestBody SignInRequest loginRequest) {
       return ResponseEntity.ok(authService.signIn(loginRequest));
    }

    @PostMapping("/public/sign-up")
    public ResponseEntity<?> registerUser(@RequestBody TenantRequest tenantRequest) {
        return ResponseEntity.ok(authService.signUp(tenantRequest));
    }

    @GetMapping("/tenant")
    public ResponseEntity<?> getUserDetails() {
        return ResponseEntity.ok(authService.getLoggedInTenant());
    }
}
