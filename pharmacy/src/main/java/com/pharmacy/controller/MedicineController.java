package com.pharmacy.controller;

import com.pharmacy.dto.MedicineDTO;
import com.pharmacy.service.MedicineService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Medicine operations.
 *
 * Endpoints mirror original Admin Menu:
 *   POST   /api/medicines          → Add Medicine (case 1)
 *   GET    /api/medicines          → View All Medicines (case 2)
 *   GET    /api/medicines/{medId}  → Search Medicine (user case 1)
 */
@RestController
@RequestMapping("/api/medicines")
@CrossOrigin(origins = "*")
public class MedicineController {

    @Autowired
    private MedicineService medicineService;

    /** Admin: Add Medicine */
    @PostMapping
    public ResponseEntity<MedicineDTO.Response> addMedicine(
            @Valid @RequestBody MedicineDTO.Request request) {
        MedicineDTO.Response response = medicineService.addMedicine(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** Admin: View All Medicines */
    @GetMapping
    public ResponseEntity<List<MedicineDTO.Response>> getAllMedicines() {
        return ResponseEntity.ok(medicineService.getAllMedicines());
    }

    /** User: Search Medicine by ID */
    @GetMapping("/{medId}")
    public ResponseEntity<MedicineDTO.Response> searchMedicine(@PathVariable String medId) {
        return ResponseEntity.ok(medicineService.searchMedicine(medId));
    }
}
