package com.pharmacy.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * JPA Entity — mirrors the original Supplier class.
 */
@Entity
@Table(name = "suppliers")
public class Supplier {

    @Id
    @Column(name = "supplier_id", nullable = false, unique = true, length = 50)
    private String id;

    @NotBlank(message = "Supplier name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Phone is required")
    @Column(nullable = false)
    private String phone;

    // ---- Constructors ----
    public Supplier() {}

    public Supplier(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    // ---- Getters & Setters ----
    public String getId()           { return id; }
    public void setId(String id)    { this.id = id; }

    public String getName()             { return name; }
    public void setName(String name)    { this.name = name; }

    public String getPhone()            { return phone; }
    public void setPhone(String phone)  { this.phone = phone; }
}
