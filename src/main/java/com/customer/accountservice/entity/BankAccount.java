package com.customer.accountservice.entity;

import java.math.BigDecimal;
import javax.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class BankAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountType accountType;

    @Column(nullable = false)
    private BigDecimal availableBalance = BigDecimal.ZERO;

    @ManyToOne
    @JoinColumn(name = "customer_number", nullable = false)
    private Customer customer;
}
