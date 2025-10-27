package com.alfarays.service;

import com.alfarays.constants.AccountConstants;
import com.alfarays.dto.AccountsDto;
import com.alfarays.dto.CustomerDto;
import com.alfarays.entity.Accounts;
import com.alfarays.entity.Customer;
import com.alfarays.exceptions.CustomerAlreadyExistsException;
import com.alfarays.exceptions.ResourceNotFoundException;
import com.alfarays.mapper.AccountsMapper;
import com.alfarays.mapper.CustomerMapper;
import com.alfarays.repository.AccountsRepository;
import com.alfarays.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountService implements IAccountService {

    private final AccountsRepository accountsRepository;
    private final CustomerRepository customerRepository;

    @Override
    public void create(CustomerDto dto) {

        Customer customer = CustomerMapper.toEntity(dto, new Customer());
        Optional<Customer> byMobile = customerRepository.findByMobile(customer.getMobile());
        if (byMobile.isPresent())
            throw new CustomerAlreadyExistsException("""
                        Customer already registered with given mobile number 
                    """
                    + customer.getMobile());
        customer = customerRepository.save(customer);
        accountsRepository.save(
                createAccount(customer)
        );
    }

    @Override
    public CustomerDto fetchAccount(String mobile) {
        Customer customer = customerRepository.findByMobile(mobile)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "mobile number", mobile));

        Accounts accounts = accountsRepository.findByCustomerId(customer.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Account", "customer id", customer.getCustomerId().toString()));

        CustomerDto dto = CustomerMapper.toDto(customer, new CustomerDto());
        dto.setAccountsDto(
                AccountsMapper.toDto(accounts, new AccountsDto())
        );

        return dto;
    }

    @Override
    public boolean update(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountsDto accountsDto = customerDto.getAccountsDto();
        if (accountsDto != null) {
            Accounts accounts = accountsRepository.findById(accountsDto.getAccountNumber())
                    .orElseThrow(
                            () -> new ResourceNotFoundException("Account", "Account Number", accountsDto.getAccountNumber().toString())
                    );

            AccountsMapper.toEntity(accountsDto, accounts);
            accounts = accountsRepository.save(accounts);
            Long customerId = accounts.getCustomerId();
            Customer customer = customerRepository.findById(customerId).orElseThrow(
                    () -> new ResourceNotFoundException("Customer", "Customer ID", customerId.toString())
            );
            CustomerMapper.toEntity(customerDto, customer);
            customerRepository.save(customer);
            isUpdated = true;
        }
        return isUpdated;
    }

    @Override
    public boolean delete(String mobile) {
        Customer customer = customerRepository.findByMobile(mobile)
                .orElseThrow(
                        () -> new ResourceNotFoundException("Customer", "mobile number", mobile)
                );
        accountsRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());
        return true;
    }

    private Accounts createAccount(Customer customer) {
        Accounts accounts = new Accounts();
        accounts.setCustomerId(customer.getCustomerId());
        long accountNumber = 100000000000L + new Random().nextInt(900000000);
        accounts.setAccountNumber(accountNumber);
        accounts.setAccountType(AccountConstants.SAVINGS);
        accounts.setBranchAddress(AccountConstants.ADDRESS);
        return accounts;
    }

}
