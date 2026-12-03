package com.customer.accountservice.service;

import com.customer.accountservice.dto.CreateRequest;
import com.customer.accountservice.dto.CustomerResponse;
import com.customer.accountservice.entity.AccountType;
import com.customer.accountservice.entity.BankAccount;
import com.customer.accountservice.entity.Customer;
import com.customer.accountservice.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {
    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void createShouldSaveCustomerAndAccount() {
        CreateRequest request = new CreateRequest();
        request.setCustomerName("Test Customer");
        request.setCustomerMobile("09081234567");
        request.setCustomerEmail("test@gmail.com");
        request.setAddress1("Test Street");
        request.setAccountType("S");

        when(customerRepository.save(any(Customer.class)))
                .thenAnswer(invocation -> (Customer) invocation.getArgument(0));

        Customer saved = customerService.create(request);

        assertEquals("Test Customer", saved.getCustomerName());
        assertEquals(1, saved.getAccounts().size());
        assertEquals(AccountType.SAVINGS,
                saved.getAccounts().get(0).getAccountType());
        assertSame(saved, saved.getAccounts().get(0).getCustomer());
    }

    @Test
    void findShouldReturnCustomerWhenItExists() {
        Customer customer = new Customer();
        customer.setCustomerNumber(123L);
        customer.setCustomerName("Test Customer");
        customer.setCustomerMobile("09081234567");
        customer.setCustomerEmail("test@gmail.com");
        customer.setAddress1("Test Street");

        BankAccount account = new BankAccount();
        account.setAccountType(AccountType.SAVINGS);
        customer.addAccount(account);

        when(customerRepository.findById(123L))
                .thenReturn(Optional.of(customer));

        CustomerResponse response = customerService.find(123L);

        assertEquals(123L, response.getCustomerNumber());
        assertEquals("Test Customer", response.getCustomerName());
        assertEquals(1, response.getAccounts().size());
    }

    @Test
    void findShouldReturnNotFoundWhenCustomerDoesNotExist() {
        when(customerRepository.findById(999L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> customerService.find(999L));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
    }
}
