package com.eazybytes.accounts.dto;

import com.eazybytes.accounts.exceptions.ValidAccountNumber;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
@Schema(
        name = "Account",
        description = "Schema to hold account details"
)
public class AccountsDTO {

    @NotEmpty(message = "Account number cannot be null or blank")
    @ValidAccountNumber(message = "Account number should be 10 digits")
    private Long accountNumber;

    @NotEmpty(message = "Account Type cannot be null or blank")
    private String accountType;

    @NotEmpty(message = "Branch Address cannot be null or blank")
    private String branchAddress;

}
