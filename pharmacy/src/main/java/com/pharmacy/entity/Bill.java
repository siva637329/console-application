package com.pharmacy.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * JPA Entity — mirrors the original Bill class.
 * billNo auto-increments from 1001 (original starts at 1000 then increments).
 */
@Entity
@Table(name = "bills")
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
                    generator = "bill_seq")
    @SequenceGenerator(name = "bill_seq", sequenceName = "bill_seq",
                       initialValue = 1001, allocationSize = 1)
    private Long billNo;

    @Column(nullable = false)
    private String customerName;

    @Column(nullable = false)
    private String customerId;

    @Column(nullable = false)
    private String customerPhone;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    private double total;

    @OneToMany(mappedBy = "bill", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BillItem> items = new ArrayList<>();

    // ---- Constructors ----
    public Bill() {}

    // ---- Business logic from original createBill() ----
    public void addItem(BillItem item) {
        item.setBill(this);
        items.add(item);
        total += item.subTotal();  // same subTotal logic as original
    }

    // ---- Getters & Setters ----
    public Long getBillNo()                     { return billNo; }

    public String getCustomerName()             { return customerName; }
    public void setCustomerName(String n)       { this.customerName = n; }

    public String getCustomerId()               { return customerId; }
    public void setCustomerId(String id)        { this.customerId = id; }

    public String getCustomerPhone()            { return customerPhone; }
    public void setCustomerPhone(String p)      { this.customerPhone = p; }

    public LocalDateTime getCreatedAt()         { return createdAt; }

    public double getTotal()                    { return total; }
    public void setTotal(double total)          { this.total = total; }

    public List<BillItem> getItems()            { return items; }
    public void setItems(List<BillItem> items)  { this.items = items; }
}
