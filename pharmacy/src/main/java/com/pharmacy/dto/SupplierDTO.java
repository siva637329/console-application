package com.pharmacy.dto;

import jakarta.validation.constraints.*;

public class SupplierDTO {

    public static class Request {
        @NotBlank(message = "Supplier ID is required")
        public String id;

        @NotBlank(message = "Supplier name is required")
        public String name;

        @NotBlank(message = "Phone is required")
        public String phone;
    }

    public static class Response {
        public String id;
        public String name;
        public String phone;

        public Response(String id, String name, String phone) {
            this.id = id;
            this.name = name;
            this.phone = phone;
        }
    }
}
