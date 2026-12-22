package com.eazybytes.accounts.controller;

import com.eazybytes.accounts.exceptions.ValidMobile;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.CustomerDTO;
import com.eazybytes.accounts.dto.ResponseDTO;
import com.eazybytes.accounts.service.IAccountsService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/accounts")
@AllArgsConstructor
@Validated
public class AccountController {

    private final IAccountsService accountsService;


    @GetMapping("/hello")
    public String hello(){
        return "Hello from Account Controller !!";
    }


    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> createAccount(@Valid @RequestBody CustomerDTO customerDTO){

        ResponseDTO responseDTO = new ResponseDTO(AccountsConstants.STATUS_201, AccountsConstants.MESSAGE_201);
        accountsService.createAccount(customerDTO);
           return ResponseEntity
           .status(HttpStatus.CREATED)
           .body(responseDTO); 
    }

    @GetMapping("/customer")
    public ResponseEntity<CustomerDTO> fetchAccountDetails(@RequestParam
                                                               @NotEmpty(message = "MobileNumber cannot be null or empty")
                                                               @ValidMobile(message = "Mobile number should be 6 digits")
                                                               String mobileNumber){
        CustomerDTO customerDTO = accountsService.getAccountByMobileNumber(mobileNumber);
        return ResponseEntity.ok(customerDTO);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDTO> updateAccountDetails(@Valid @RequestBody CustomerDTO customerDTO){

            boolean isUpdated = accountsService.updateAccounts(customerDTO);
            if(isUpdated){
                return ResponseEntity.status(HttpStatus.OK)
                        .body(new ResponseDTO(AccountsConstants.STATUS_200,AccountsConstants.MESSAGE_200));
            }else{
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(new ResponseDTO(AccountsConstants.STATUS_500,AccountsConstants.MESSAGE_500));
            }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDTO> deleteAccountDetails(@RequestParam
                                                                @NotEmpty(message = "MobileNumber cannot be null or empty")
                                                                @ValidMobile(message = "Mobile number should be 6 digits")
                                                                String mobileNumber){

        boolean isDeleted = accountsService.deleteAccount(mobileNumber);
        if(isDeleted){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDTO(AccountsConstants.STATUS_200 , AccountsConstants.MESSAGE_200));
        }else{
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDTO(AccountsConstants.STATUS_500 , AccountsConstants.MESSAGE_500));
        }

    }

}
