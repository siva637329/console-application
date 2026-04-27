package com.pharmacy.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * JPA Entity — mirrors the original Medicine class.
 * medId, name, price, quantity are preserved exactly.
 */
@Entity
@Table(name = "medicines")
public class Medicine {

    @Id
    @Column(name = "med_id", nullable = false, unique = true, length = 50)
    private String medId;

    @NotBlank(message = "Medicine name is required")
    @Column(nullable = false)
    private String name;

    @Positive(message = "Price must be positive")
    @Column(nullable = false)
    private double price;

    @Min(value = 0, message = "Quantity cannot be negative")
    @Column(nullable = false)
    private int quantity;

    // ---- Constructors ----
    public Medicine() {}

    public Medicine(String medId, String name, double price, int quantity) {
        this.medId = medId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // ---- Getters & Setters ----
    public String getMedId()            { return medId; }
    public void setMedId(String medId)  { this.medId = medId; }

    public String getName()             { return name; }
    public void setName(String name)    { this.name = name; }

    public double getPrice()            { return price; }
    public void setPrice(double price)  { this.price = price; }

    public int getQuantity()                { return quantity; }
    public void setQuantity(int quantity)   { this.quantity = quantity; }
}
