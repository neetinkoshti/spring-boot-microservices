package com.eazybytes.accounts.service.impl;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.AccountsDTO;
import com.eazybytes.accounts.dto.CustomerDTO;
import com.eazybytes.accounts.entity.Accounts;
import com.eazybytes.accounts.entity.Customer;
import com.eazybytes.accounts.exceptions.CustomerAlreadyExistsException;
import com.eazybytes.accounts.exceptions.ResourceNotFoundException;
import com.eazybytes.accounts.mapper.AccountMapper;
import com.eazybytes.accounts.mapper.CustomerMapper;
import com.eazybytes.accounts.repository.AccountsRepository;
import com.eazybytes.accounts.repository.CustomerRepository;
import com.eazybytes.accounts.service.IAccountsService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AccountServiceImpl  implements IAccountsService {

    private  final AccountsRepository accountsRepository;
    private  final CustomerRepository customerRepository;

    @Override
    public void createAccount(CustomerDTO customerDTO) {
        // Implementation logic for creating an account

        Customer customer = CustomerMapper.mapToCustomer(customerDTO, new Customer());

        
        if(customerRepository.findByMobileNumber(customerDTO.getMobileNumber()).isPresent()){
            throw new CustomerAlreadyExistsException("Customer with mobile number " + customerDTO.getMobileNumber() + " already exists.");
        }

        customer.setCreatedAt(LocalDateTime.now());
        customer.setCreatedBy(AccountsConstants.CREATED_BY);

        Customer savedCustomer = customerRepository.save(customer);

        accountsRepository.save(createNewAccounts(savedCustomer));
    }

    private Accounts createNewAccounts(Customer savedCustomer) {

        Accounts accounts = new Accounts();
        accounts.setCustomerId(savedCustomer.getCustomerId());

        long randomAccountNumber = new Random().nextInt(900000000) + 100000000; // Generate a random 9-digit account number

        accounts.setCreatedAt(LocalDateTime.now());
        accounts.setCreatedBy(AccountsConstants.CREATED_BY);
        accounts.setAccountNumber(randomAccountNumber); // Generate a random account number
        accounts.setAccountType(AccountsConstants.SAVINGS); // Set the account type to "Savings"
        accounts.setBranchAddress(AccountsConstants.ADDRESS); // Set the branch address
        return accounts;
    }

    @Override
    public CustomerDTO getAccountByMobileNumber(String mobileNumber) {

        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber));

        Accounts account = accountsRepository.findByCustomerId(customer.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Account", "customerId", customer.getCustomerId().toString()));        

            CustomerDTO customerDto = CustomerMapper.mapToCustomerDTO(customer, new CustomerDTO());
            customerDto.setAccountsDTO(AccountMapper.mapToAccountsDTO(account , new AccountsDTO()));


        return customerDto;
    }

    @Override
    public boolean updateAccounts(CustomerDTO customerDTO){

        boolean isUpdated =false;
        AccountsDTO accountsDTO = customerDTO.getAccountsDTO();
        if(accountsDTO!=null){
             Accounts accounts = accountsRepository.findById(accountsDTO.getAccountNumber())
                    .orElseThrow(() -> new ResourceNotFoundException("Account","AccountNumber",accountsDTO.getAccountNumber().toString()));

            accounts = AccountMapper.mapToAccounts(accountsDTO,accounts);
            accounts.setUpdatedAt(LocalDateTime.now());
            accounts.setUpdatedBy(AccountsConstants.UPDATED_BY);
            accounts = accountsRepository.save(accounts);

            Long customerId = accounts.getCustomerId();

            Customer customer = customerRepository.findById(customerId)
                    .orElseThrow(()->new ResourceNotFoundException("Customer","CustomerId",customerId.toString()));

            customer = CustomerMapper.mapToCustomer(customerDTO,customer);
            customer.setUpdatedAt(LocalDateTime.now());
            customer.setUpdatedBy(AccountsConstants.UPDATED_BY);
            customerRepository.save(customer);

            isUpdated=true;
        }
        return isUpdated;
    }

    @Override
    public boolean deleteAccount(String mobileNumber) {

        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                    .orElseThrow(() -> new ResourceNotFoundException("Customer","MobileNumber",mobileNumber));


        accountsRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());

        return true;
    }


}
