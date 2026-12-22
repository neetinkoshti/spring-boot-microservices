package com.eazybytes.accounts.dto;

import com.eazybytes.accounts.exceptions.ValidMobile;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.validation.annotation.Validated;

@Data
@NoArgsConstructor
public class CustomerDTO {

    @NonNull
    @NotEmpty(message = "customer name cannot be null or empty")
    private String name;

    @NotEmpty(message = "Email cannot be null or empty")
    @Email(message = "Email should be valid")
    private String email;

    @NotEmpty(message = "MobileNumber cannot be null or empty")
    @ValidMobile(message = "Mobile number should be 6 digits")
    private String mobileNumber;

    private AccountsDTO accountsDTO;
}
