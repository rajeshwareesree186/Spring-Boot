
package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.BankAccount;

public interface BankAccountRepository
        extends JpaRepository<BankAccount, Integer> {

    Optional<BankAccount> findByAccountNumber(String accountNumber);

    List<BankAccount> findByAccountType(String accountType);

    boolean existsByAccountNumber(String accountNumber);

    boolean existsByAccountNumberAndIdNot(
            String accountNumber, int id);
}
