package com.trustbanc.crudassessment.repository;

import com.trustbanc.crudassessment.model.CustomerAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerAccountRepository extends JpaRepository<CustomerAccount, Long> {
    Optional<CustomerAccount> findByAccountNumber(String accountNumber);
    boolean existsByAccountNumber(String accountNumber);

}
