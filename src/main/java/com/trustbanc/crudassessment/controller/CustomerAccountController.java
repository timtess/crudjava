package com.trustbanc.crudassessment.controller;

import com.trustbanc.crudassessment.dto.AccountDto;
import com.trustbanc.crudassessment.dto.CustomerUpdateDto;
import com.trustbanc.crudassessment.model.CustomerAccount;
import com.trustbanc.crudassessment.service.CustomerAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/account")
public class CustomerAccountController {

    CustomerAccountService customerAccountService;

    @Autowired
    public CustomerAccountController(CustomerAccountService customerAccountService) {
        this.customerAccountService = customerAccountService;
    }

    @GetMapping()
    public ResponseEntity<?> getCustomerAccount() {
        return ResponseEntity.ok(customerAccountService.getAllAccount());
    }


    @PostMapping("/create")
    public ResponseEntity<?> createCustomerAccount(@Valid @RequestBody AccountDto accountDto) {
        CustomerAccount customerAccount;
        try {
            customerAccount = customerAccountService.createAccount(accountDto);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(customerAccount, HttpStatus.CREATED);
    }

    @PutMapping("/{accountNumber}")
    public ResponseEntity<CustomerAccount> updateCustomerAccount(@Valid @PathVariable("accountNumber") String accnountNumber, @RequestBody CustomerUpdateDto customerUpdateDto) {
        CustomerAccount updatedAccount = customerAccountService.updateAccount(accnountNumber, customerUpdateDto);
        return ResponseEntity.ok(updatedAccount);
    }

    @PutMapping("/{accountNumber}/disable")
    public ResponseEntity<String> disableCustomerAccount(@Valid @PathVariable("accountNumber") String accnountNumber) {
        String disableAccount = customerAccountService.disableAccount(accnountNumber);
        return ResponseEntity.ok(disableAccount);
    }

    @PutMapping("/{accountNumber}/enable")
    public ResponseEntity<String> enableCustomerAccount(@Valid @PathVariable("accountNumber") String accnountNumber) {
        String enableAccount = customerAccountService.enableAccount(accnountNumber);
        return ResponseEntity.ok(enableAccount);
    }

    @DeleteMapping("/{accountNumber}/delete")
    public ResponseEntity<String> deleteCustomerAccount(@Valid @PathVariable("accountNumber") String accnountNumber) {
        String deleteAccount = customerAccountService.deleteAccount(accnountNumber);
        return ResponseEntity.ok(deleteAccount);
    }

}