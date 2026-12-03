package com.customer.accountservice.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateRequest {
    @NotBlank
    @Size(max = 50)
    private String customerName;

    @NotBlank
    @Size(max = 20)
    private String customerMobile;

    @NotBlank(message = "Email is required field")
    @Email
    @Size(max = 50)
    private String customerEmail;

    @NotBlank
    @Size(max = 100)
    private String address1;

    @Size(max = 100)
    private String address2;

    @NotBlank
    @Pattern(regexp = "S|C", message = "Account type must be S or C")
    private String accountType;
}
