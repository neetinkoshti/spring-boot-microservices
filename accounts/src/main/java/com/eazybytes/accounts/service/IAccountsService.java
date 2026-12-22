package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.CustomerDTO;
import com.eazybytes.accounts.entity.Customer;

public interface IAccountsService {

    void createAccount(CustomerDTO customerDTO);

    CustomerDTO getAccountByMobileNumber(String mobileNumber);

    boolean updateAccounts(CustomerDTO customerDTO);

    boolean deleteAccount(String mobileNumber);
}
