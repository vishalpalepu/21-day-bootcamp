package com.example.springboot_demo.service;

import com.example.springboot_demo.repository.AccountRepository;
import com.example.springboot_demo.repository.CustomerRepository;
import com.example.springboot_demo.dto.request.AccountRequest;
import com.example.springboot_demo.dto.response.AccountResponse;
import com.example.springboot_demo.entity.Account;
import com.example.springboot_demo.entity.Customer;
import com.example.springboot_demo.exception.AccountNotFoundException;
import com.example.springboot_demo.exception.CustomerNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public AccountService(AccountRepository accountRepository, CustomerRepository customerRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    public AccountResponse createAccount(Long customerId, AccountRequest accountRequest) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException(customerId));

        // customer is neccessary for an Account, if No Customer No account at all
        // Check if Customer exists, then set the Customer to have a relationship
        Account account = mapToEntity(accountRequest);
        account.setCustomer(customer);

        return mapToResponse(accountRepository.save(account));
    }

    public List<AccountResponse> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public AccountResponse getAccountById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));

        return mapToResponse(account);
    }

    public void deleteAccountById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));

        accountRepository.delete(account);
    }

    public boolean existsById(Long id) {
        return accountRepository.existsById(id);
    }

    private Account mapToEntity(AccountRequest accountRequest) {
        Account account = new Account();

        account.setAccountNumber(accountRequest.getAccountNumber());
        account.setBalance(accountRequest.getBalance());
        return account;
    }

    private AccountResponse mapToResponse(Account account) {
        AccountResponse accountResponse = new AccountResponse();

        accountResponse.setId(account.getId());
        accountResponse.setAccountNumber(account.getAccountNumber());
        accountResponse.setBalance(account.getBalance());
        accountResponse.setCustomerId(account.getCustomer().getId());
        return accountResponse;
    }
}
