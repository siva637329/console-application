package com.pharmacy.controller;

import com.pharmacy.dto.LoginDTO;
import com.pharmacy.service.LoginService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for Login operations.
 *
 * Endpoints mirror original LoginSystem:
 *   POST /api/auth/admin  → Admin Login (role == 1)
 *   POST /api/auth/user   → User Login  (role == 2)
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class LoginController {

    @Autowired
    private LoginService loginService;

    /** Admin Login — credentials: admin / 1234 (same as original) */
    @PostMapping("/admin")
    public ResponseEntity<LoginDTO.Response> adminLogin(
            @Valid @RequestBody LoginDTO.Request request) {
        return ResponseEntity.ok(loginService.login(request));
    }

    /** User Login — no credentials needed (same as original) */
    @PostMapping("/user")
    public ResponseEntity<LoginDTO.Response> userLogin() {
        return ResponseEntity.ok(loginService.userLogin());
    }
}
