package com.pharmacy.controller;

import com.pharmacy.dto.BillDTO;
import com.pharmacy.service.BillService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Billing operations.
 *
 * Endpoints mirror original User Menu:
 *   POST  /api/bills  → Order Medicine / Create Bill (case 2)
 *   GET   /api/bills  → View all bills
 */
@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins = "*")
public class BillController {

    @Autowired
    private BillService billService;

    /** User: Create Bill (Order Medicine) */
    @PostMapping
    public ResponseEntity<BillDTO.Response> createBill(
            @Valid @RequestBody BillDTO.Request request) {
        BillDTO.Response response = billService.createBill(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** View all bills */
    @GetMapping
    public ResponseEntity<List<BillDTO.Response>> getAllBills() {
        return ResponseEntity.ok(billService.getAllBills());
    }
}
