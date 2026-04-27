package com.pharmacy.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginDTO {

    public static class Request {
        @NotBlank(message = "Username is required")
        public String username;

        @NotBlank(message = "Password is required")
        public String password;
    }

    public static class Response {
        public String role;
        public String message;

        public Response(String role, String message) {
            this.role = role;
            this.message = message;
        }
    }
}
