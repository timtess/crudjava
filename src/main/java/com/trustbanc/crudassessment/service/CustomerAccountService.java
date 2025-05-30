package com.trustbanc.crudassessment.service;

import com.trustbanc.crudassessment.dto.AccountDto;
import com.trustbanc.crudassessment.dto.CustomerUpdateDto;
import com.trustbanc.crudassessment.model.CustomerAccount;

import java.util.List;

public interface CustomerAccountService {

    CustomerAccount createAccount(AccountDto accountDto) throws Exception;
    List<CustomerAccount> getAllAccount();
    String disableAccount(String accountNumber) ;
    String enableAccount(String accountNumber) ;
    String deleteAccount(String accountNumber) ;
    CustomerAccount updateAccount(String accountNumber, CustomerUpdateDto updatedCustomerAccount);

}
