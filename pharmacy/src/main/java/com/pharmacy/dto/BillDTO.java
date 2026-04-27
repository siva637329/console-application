package com.pharmacy.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public class BillDTO {

    public static class BillItemRequest {
        @NotBlank(message = "Medicine ID is required")
        public String medId;

        @Positive(message = "Quantity must be positive")
        public int qty;
    }

    public static class Request {
        @NotBlank(message = "Customer name is required")
        public String customerName;

        @NotBlank(message = "Customer ID is required")
        public String customerId;

        @NotBlank(message = "Customer phone is required")
        public String customerPhone;

        @NotEmpty(message = "At least one item is required")
        public List<BillItemRequest> items;
    }

    public static class ItemResponse {
        public String medicineName;
        public int qty;
        public double subTotal;

        public ItemResponse(String medicineName, int qty, double subTotal) {
            this.medicineName = medicineName;
            this.qty = qty;
            this.subTotal = subTotal;
        }
    }

    public static class Response {
        public Long billNo;
        public String customerName;
        public String customerId;
        public String customerPhone;
        public List<ItemResponse> items;
        public double total;

        public Response(Long billNo, String customerName, String customerId,
                        String customerPhone, List<ItemResponse> items, double total) {
            this.billNo = billNo;
            this.customerName = customerName;
            this.customerId = customerId;
            this.customerPhone = customerPhone;
            this.items = items;
            this.total = total;
        }
    }
}
