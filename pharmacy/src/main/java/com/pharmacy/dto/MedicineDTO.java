package com.pharmacy.dto;

import jakarta.validation.constraints.*;

// ============================================================
// Medicine DTOs
// ============================================================
public class MedicineDTO {

    public static class Request {
        @NotBlank(message = "Medicine ID is required")
        public String medId;

        @NotBlank(message = "Medicine name is required")
        public String name;

        @Positive(message = "Price must be positive")
        public double price;

        @Min(value = 0, message = "Quantity cannot be negative")
        public int quantity;
    }

    public static class Response {
        public String medId;
        public String name;
        public double price;
        public int quantity;

        public Response(String medId, String name, double price, int quantity) {
            this.medId = medId;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }
    }
}
