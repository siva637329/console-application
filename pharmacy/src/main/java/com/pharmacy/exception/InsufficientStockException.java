package com.pharmacy.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// ============================================================
// 2. Insufficient Stock (400) — mirrors original "Insufficient Stock!" check
// ============================================================
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String medicineName, int available, int requested) {
        super("Insufficient stock for '" + medicineName +
              "'. Available: " + available + ", Requested: " + requested);
    }
}
