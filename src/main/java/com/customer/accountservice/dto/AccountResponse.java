package com.customer.accountservice.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AccountResponse {
    private Long accountNumber;
    private String accountType;
    private BigDecimal availableBalance;
}
