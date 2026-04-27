package com.pharmacy.repository;

import com.pharmacy.entity.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Replaces file-based Inventory.saveToFile() / loadFromFile().
 * JPA now handles persistence automatically.
 */
@Repository
public interface MedicineRepository extends JpaRepository<Medicine, String> {
}
