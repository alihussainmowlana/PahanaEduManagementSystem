package com.icbt.PahanaEdu_Billing.System.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String accountNumber;
    private String name;
    private String address;
    private String telephone;
    private LocalDateTime registrationDate;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Bill> bills;

    public Customer() {
        this.registrationDate = LocalDateTime.now(); // default to current time
    }

    public Customer(String accountNumber, String name, String address, String telephone) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.address = address;
        this.telephone = telephone;
    }

    public int getUnitsConsumed() {
        // Calculate total units from bills
        return bills != null ? bills.stream()
                .flatMap(b -> b.getBillItems().stream())
                .mapToInt(BillItem::getQuantity)
                .sum() : 0;
    }
}