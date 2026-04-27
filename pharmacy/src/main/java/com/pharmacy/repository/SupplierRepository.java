package com.pharmacy.repository;

import com.pharmacy.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Replaces file-based SupplierManager.saveToFile() / loadFromFile().
 */
@Repository
public interface SupplierRepository extends JpaRepository<Supplier, String> {
}
