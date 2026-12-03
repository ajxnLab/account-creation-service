package com.customer.accountservice.service;

import java.util.List;
import java.util.stream.Collectors;

import com.customer.accountservice.dto.AccountResponse;
import com.customer.accountservice.dto.CreateRequest;
import com.customer.accountservice.dto.CustomerResponse;
import com.customer.accountservice.entity.AccountType;
import com.customer.accountservice.entity.BankAccount;
import com.customer.accountservice.entity.Customer;
import com.customer.accountservice.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public Customer create(CreateRequest request) {
        Customer customer = new Customer();
        customer.setCustomerName(request.getCustomerName());
        customer.setCustomerMobile(request.getCustomerMobile());
        customer.setCustomerEmail(request.getCustomerEmail());
        customer.setAddress1(request.getAddress1());
        customer.setAddress2(request.getAddress2());

        BankAccount account = new BankAccount();
        account.setAccountType(AccountType.fromCode(request.getAccountType()));

        customer.addAccount(account);

        return customerRepository.save(customer);
    }

    @Transactional(readOnly = true)
    public CustomerResponse find(Long customerNumber) {
        Customer customer = customerRepository.findById(customerNumber)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found"));

        List<AccountResponse> accounts = customer.getAccounts().stream()
                .map(account -> new AccountResponse(
                        account.getAccountNumber(),
                        account.getAccountType().getDisplayName(),
                        account.getAvailableBalance()))
                .collect(Collectors.toList());

        CustomerResponse response = new CustomerResponse();
        response.setCustomerNumber(customer.getCustomerNumber());
        response.setCustomerName(customer.getCustomerName());
        response.setCustomerMobile(customer.getCustomerMobile());
        response.setCustomerEmail(customer.getCustomerEmail());
        response.setAddress1(customer.getAddress1());
        response.setAddress2(customer.getAddress2());
        response.setAccounts(accounts);
        response.setTransactionStatusCode(200);
        response.setTransactionStatusDescription("Customer Account found");

        return response;
    }
}
