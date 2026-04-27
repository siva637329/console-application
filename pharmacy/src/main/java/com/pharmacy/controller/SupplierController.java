package com.pharmacy.controller;

import com.pharmacy.dto.SupplierDTO;
import com.pharmacy.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Supplier operations.
 *
 * Endpoints mirror original Admin Menu:
 *   POST  /api/suppliers  → Add Supplier (case 3)
 *   GET   /api/suppliers  → View Suppliers (case 4)
 */
@RestController
@RequestMapping("/api/suppliers")
@CrossOrigin(origins = "*")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    /** Admin: Add Supplier */
    @PostMapping
    public ResponseEntity<SupplierDTO.Response> addSupplier(
            @Valid @RequestBody SupplierDTO.Request request) {
        SupplierDTO.Response response = supplierService.addSupplier(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** Admin: View All Suppliers */
    @GetMapping
    public ResponseEntity<List<SupplierDTO.Response>> getAllSuppliers() {
        return ResponseEntity.ok(supplierService.getAllSuppliers());
    }
}
