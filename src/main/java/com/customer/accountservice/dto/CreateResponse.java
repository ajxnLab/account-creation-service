package com.customer.accountservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateResponse {
    private Long customerNumber;
    private int transactionStatusCode;
    private String transactionStatusDescription;
}
