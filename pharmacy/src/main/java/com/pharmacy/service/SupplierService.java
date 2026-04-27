package com.pharmacy.service;

import com.pharmacy.dto.SupplierDTO;
import com.pharmacy.entity.Supplier;
import com.pharmacy.exception.DuplicateResourceException;
import com.pharmacy.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer — contains all business logic originally in SupplierManager class.
 * File-based persistence replaced by JPA.
 */
@Service
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    // ---- Original: sm.addSupplier() ----
    public SupplierDTO.Response addSupplier(SupplierDTO.Request request) {
        if (supplierRepository.existsById(request.id)) {
            throw new DuplicateResourceException(
                "Supplier with ID '" + request.id + "' already exists.");
        }
        Supplier supplier = new Supplier(request.id, request.name, request.phone);
        Supplier saved = supplierRepository.save(supplier);
        return toResponse(saved);
    }

    // ---- Original: sm.showSuppliers() ----
    public List<SupplierDTO.Response> getAllSuppliers() {
        return supplierRepository.findAll()
            .stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    // ---- Mapper ----
    private SupplierDTO.Response toResponse(Supplier s) {
        return new SupplierDTO.Response(s.getId(), s.getName(), s.getPhone());
    }
}
