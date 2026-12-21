package com.eazybytes.accounts.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.CustomerDTO;
import com.eazybytes.accounts.dto.ResponseDTO;
import com.eazybytes.accounts.service.IAccountsService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/accounts")
@AllArgsConstructor
public class AccountController {

    private final IAccountsService accountsService;


    @GetMapping("/hello")
    public String hello(){
        return "Hello from Account Controller !!";
    }


    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> createAccount(@RequestBody CustomerDTO customerDTO){

        ResponseDTO responseDTO = new ResponseDTO(AccountsConstants.STATUS_201, AccountsConstants.MESSAGE_201);
        accountsService.createAccount(customerDTO);
           return ResponseEntity
           .status(HttpStatus.CREATED)
           .body(responseDTO); 
    }

    @GetMapping("/customer")
    public ResponseEntity<CustomerDTO> fetchAccountDetails(@RequestParam String mobileNumber){
        CustomerDTO customerDTO = accountsService.getAccountByMobileNumber(mobileNumber);
        return ResponseEntity.ok(customerDTO);
    }
}
