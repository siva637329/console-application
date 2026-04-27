package com.pharmacy.entity;

import jakarta.persistence.*;

/**
 * JPA Entity — mirrors original BillItem class.
 * subTotal() logic is preserved: price * qty.
 */
@Entity
@Table(name = "bill_items")
public class BillItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bill_no", nullable = false)
    private Bill bill;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "med_id", nullable = false)
    private Medicine medicine;

    @Column(nullable = false)
    private int qty;

    // ---- Constructors ----
    public BillItem() {}

    public BillItem(Medicine medicine, int qty) {
        this.medicine = medicine;
        this.qty = qty;
    }

    /** Mirrors original BillItem.subTotal() */
    public double subTotal() {
        return medicine.getPrice() * qty;
    }

    // ---- Getters & Setters ----
    public Long getId()                         { return id; }

    public Bill getBill()                       { return bill; }
    public void setBill(Bill bill)              { this.bill = bill; }

    public Medicine getMedicine()               { return medicine; }
    public void setMedicine(Medicine medicine)  { this.medicine = medicine; }

    public int getQty()                         { return qty; }
    public void setQty(int qty)                 { this.qty = qty; }
}
