package com.pharmacy.service;

import com.pharmacy.dto.MedicineDTO;
import com.pharmacy.entity.Medicine;
import com.pharmacy.exception.DuplicateResourceException;
import com.pharmacy.exception.ResourceNotFoundException;
import com.pharmacy.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer — contains all business logic originally in Inventory class.
 * File-based persistence is replaced by JPA (MedicineRepository).
 */
@Service
public class MedicineService {

    @Autowired
    private MedicineRepository medicineRepository;

    // ---- Original: inventory.addMedicine() ----
    public MedicineDTO.Response addMedicine(MedicineDTO.Request request) {
        if (medicineRepository.existsById(request.medId)) {
            throw new DuplicateResourceException(
                "Medicine with ID '" + request.medId + "' already exists.");
        }
        Medicine medicine = new Medicine(
            request.medId, request.name, request.price, request.quantity
        );
        Medicine saved = medicineRepository.save(medicine);
        return toResponse(saved);
    }

    // ---- Original: inventory.searchMedicine(id) ----
    public MedicineDTO.Response searchMedicine(String medId) {
        Medicine medicine = medicineRepository.findById(medId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Medicine not found with ID: " + medId));
        return toResponse(medicine);
    }

    // ---- Original: inventory.displayAll() ----
    public List<MedicineDTO.Response> getAllMedicines() {
        return medicineRepository.findAll()
            .stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    // ---- Internal: used by BillService to deduct stock ----
    public Medicine getMedicineEntity(String medId) {
        return medicineRepository.findById(medId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Medicine not found with ID: " + medId));
    }

    public Medicine saveMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    // ---- Mapper ----
    private MedicineDTO.Response toResponse(Medicine m) {
        return new MedicineDTO.Response(m.getMedId(), m.getName(), m.getPrice(), m.getQuantity());
    }
}
