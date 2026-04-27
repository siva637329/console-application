package com.pharmacy.service;

import com.pharmacy.dto.LoginDTO;
import com.pharmacy.exception.InvalidCredentialsException;
import org.springframework.stereotype.Service;

/**
 * Service layer — mirrors original LoginSystem.login() logic exactly.
 * Admin credentials: username="admin", password="1234" (same as original).
 *
 * NOTE: For production, move credentials to environment variables
 * and use Spring Security with BCrypt password hashing.
 */
@Service
public class LoginService {

    // ---- Credentials from original LoginSystem ----
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "1234";

    public LoginDTO.Response login(LoginDTO.Request request) {
        if (ADMIN_USERNAME.equals(request.username) &&
            ADMIN_PASSWORD.equals(request.password)) {
            return new LoginDTO.Response("ADMIN", "Admin login successful.");
        }
        // ---- Original: "Invalid Login! Try again." ----
        throw new InvalidCredentialsException();
    }

    /** User (customer) login — no credentials required (mirrors original role==2 path) */
    public LoginDTO.Response userLogin() {
        return new LoginDTO.Response("USER", "User login successful.");
    }
}
