package com.trustbanc.crudassessment.service;

import com.trustbanc.crudassessment.dto.AccountDto;
import com.trustbanc.crudassessment.dto.CustomerUpdateDto;
import com.trustbanc.crudassessment.model.CustomerAccount;
import com.trustbanc.crudassessment.repository.CustomerAccountRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class CustomerAccountServiceImpl implements CustomerAccountService {

    private CustomerAccountRepository customerAccountRepository;

    public CustomerAccountServiceImpl(CustomerAccountRepository customerAccountRepository) {
        this.customerAccountRepository = customerAccountRepository;
    }

    public CustomerAccount createAccount(AccountDto userAccount) throws Exception {
        Optional<CustomerAccount> customerAccount = customerAccountRepository.findByAccountNumber(userAccount.getAccountNumber());
        if(!customerAccount.isPresent()){
            CustomerAccount customerAccount1 = new CustomerAccount();
            customerAccount1.setAccountNumber(generateAccountNumber());
            customerAccount1.setName(userAccount.getCustomerName());
            customerAccount1.setCustomerAddress(userAccount.getCustomerAddress());
            customerAccount1.setCustomerEmail(userAccount.getCustomerEmail());
            customerAccount1.setCustomerPhone(userAccount.getCustomerPhone());
            return customerAccountRepository.save(customerAccount1);
        } else {
            throw new Exception("Record already exist");
        }
    }


    @Override
    public List<CustomerAccount> getAllAccount() {
        return customerAccountRepository.findAll();
    }

    @Override
    public String disableAccount(String accountNumber)  {
        Optional <CustomerAccount> customerAccount = customerAccountRepository.findByAccountNumber(accountNumber);
        if (!customerAccount.isPresent()) {
            return "Record does not exist";
        } else {
            customerAccount.get().setStatus(false);
            customerAccountRepository.save(customerAccount.get());
            return "Account Disabled";
        }
    }

    @Override
    public String enableAccount(String accountNumber)  {
        Optional <CustomerAccount> customerAccount = customerAccountRepository.findByAccountNumber(accountNumber);
        if (!customerAccount.isPresent()) {
            return "Record does not exist";
        } else {
            customerAccount.get().setStatus(true);
            customerAccountRepository.save(customerAccount.get());
            return "Account Enabled";
        }
    }

    @Override
    public String deleteAccount(String accountNumber)  {
        Optional <CustomerAccount> customerAccount = customerAccountRepository.findByAccountNumber(accountNumber);
        if (!customerAccount.isPresent()) {
            return "Record does not exist";
        } else {
            customerAccountRepository.delete(customerAccount.get());
            return "Account Deleted";
        }
    }

    @Override
    public CustomerAccount updateAccount(String accountNumber, CustomerUpdateDto customerUpdateDto) {
        Optional<CustomerAccount> customerAccountOptional = customerAccountRepository.findByAccountNumber(accountNumber);
        if (!customerAccountOptional.isPresent()) {
            throw new RuntimeException("Account Number does not exist");
        }
        CustomerAccount customerAccount = customerAccountOptional.get();
        customerAccount.setName(customerUpdateDto.getCustomerName());
        customerAccount.setCustomerEmail(customerUpdateDto.getCustomerEmail());
        customerAccount.setCustomerPhone(customerUpdateDto.getCustomerPhone());
        return customerAccountRepository.save(customerAccount);
    }

    private String generateAccountNumber() {
        String accountNumber;
        do {
            Random random = new Random();
            StringBuilder sb = new StringBuilder();
            sb.append(random.nextInt(9) + 1);
            for (int i = 1; i < 10; i++) {
                sb.append(random.nextInt(10));
            }
            accountNumber = sb.toString();
        } while (customerAccountRepository.existsByAccountNumber(accountNumber));
        return accountNumber;
    }

}
