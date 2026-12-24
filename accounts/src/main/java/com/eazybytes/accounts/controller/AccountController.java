package com.eazybytes.accounts.controller;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.CustomerDTO;
import com.eazybytes.accounts.dto.ErrorResponseDTO;
import com.eazybytes.accounts.dto.ResponseDTO;
import com.eazybytes.accounts.exceptions.ValidMobile;
import com.eazybytes.accounts.service.IAccountsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Crud rest API for Accounts ",
        description = "CRUD REST API for create , update, delete and fetch for accounts details"
)
@RestController
@RequestMapping("/api/v1/accounts")
@AllArgsConstructor
@Validated
public class AccountController {

    private final IAccountsService accountsService;


    @Operation(
            summary = "Health check Account REST API",
            description = "REST API to check if its up and running"
    )
    @GetMapping("/health")
    public String healthCheck(){
        return "Account Service up and running!";
    }

    @Operation(
            summary = "Create Account REST API",
            description = "REST API to create new Account and customer for the bank. "
    )
    @ApiResponse(
            responseCode = "201",
            description = "Resource created"
    )
    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> createAccount(@Valid @RequestBody CustomerDTO customerDTO){

        ResponseDTO responseDTO = new ResponseDTO(AccountsConstants.STATUS_201, AccountsConstants.MESSAGE_201);
        accountsService.createAccount(customerDTO);
           return ResponseEntity
           .status(HttpStatus.CREATED)
           .body(responseDTO); 
    }

    @Operation(
            summary = "Fetch Account REST API",
            description = "REST API to Fetch Account and customer details based on mobile Number"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Response SUCCESS"
    )
    @GetMapping("/customer")
    public ResponseEntity<CustomerDTO> fetchAccountDetails(@RequestParam
                                                               @NotEmpty(message = "MobileNumber cannot be null or empty")
                                                               @ValidMobile(message = "Mobile number should be 10 digits")
                                                               String mobileNumber){
        CustomerDTO customerDTO = accountsService.getAccountByMobileNumber(mobileNumber);
        return ResponseEntity.ok(customerDTO);
    }

    @Operation(
            summary = "Update Account REST API",
            description = "REST API to Update Account and customer details after validating request"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Response SUCCESS"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Exceptional failed for Update"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "INTERNAL SERVER ERROR",
                    content = @Content(
                            schema = @Schema(
                                    implementation = ErrorResponseDTO.class
                            )
                    )
            )
    })
    @PutMapping("/update")
    public ResponseEntity<ResponseDTO> updateAccountDetails(@Valid @RequestBody CustomerDTO customerDTO){

            boolean isUpdated = accountsService.updateAccounts(customerDTO);
            if(isUpdated){
                return ResponseEntity.status(HttpStatus.OK)
                        .body(new ResponseDTO(AccountsConstants.STATUS_200,AccountsConstants.MESSAGE_200));
            }else{
                return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                        .body(new ResponseDTO(AccountsConstants.STATUS_417,AccountsConstants.MESSAGE_417_UPDATE));
            }
    }

    @Operation(
            summary = "DELETE Account REST API",
            description = "REST API to Delete Account and customer based on mobile number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Response SUCCESS"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Exceptional failed for Delete"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "INTERNAL SERVER ERROR"
            )
    })
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDTO> deleteAccountDetails(@RequestParam
                                                                @NotEmpty(message = "MobileNumber cannot be null or empty")
                                                                @ValidMobile(message = "Mobile number should be 10 digits")
                                                                String mobileNumber){

        boolean isDeleted = accountsService.deleteAccount(mobileNumber);
        if(isDeleted){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDTO(AccountsConstants.STATUS_200 , AccountsConstants.MESSAGE_200));
        }else{
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDTO(AccountsConstants.STATUS_417 , AccountsConstants.MESSAGE_417_DELETE));
        }

    }

}
