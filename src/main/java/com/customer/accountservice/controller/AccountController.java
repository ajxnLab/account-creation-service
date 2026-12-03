package com.customer.accountservice.controller;

import javax.validation.Valid;

import com.customer.accountservice.dto.CreateRequest;
import com.customer.accountservice.dto.CreateResponse;
import com.customer.accountservice.dto.CustomerResponse;
import com.customer.accountservice.entity.Customer;
import com.customer.accountservice.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {
    private final CustomerService customerService;

    public AccountController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<CreateResponse> create(
            @Valid @RequestBody CreateRequest request) {

        Customer saved = customerService.create(request);

        CreateResponse response = new CreateResponse(
                saved.getCustomerNumber(),
                HttpStatus.CREATED.value(),
                "Customer account created");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{customerNumber}")
    public ResponseEntity<CustomerResponse> find(
            @PathVariable Long customerNumber) {

        CustomerResponse response = customerService.find(customerNumber);
        return ResponseEntity.ok(response);
    }
}
