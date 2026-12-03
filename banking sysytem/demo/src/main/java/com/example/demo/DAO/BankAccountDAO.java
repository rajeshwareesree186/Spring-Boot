
package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.Entity.BankAccount;
import com.example.demo.Repository.BankAccountRepository;

@Repository
public class BankAccountDAO {

    private final BankAccountRepository repository;

    public BankAccountDAO(BankAccountRepository repository) {
        this.repository = repository;
    }

    public BankAccount save(BankAccount account) {
        return repository.save(account);
    }

    public List<BankAccount> getAll() {
        return repository.findAll();
    }

    public Optional<BankAccount> getById(int id) {
        return repository.findById(id);
    }

    public Optional<BankAccount> getByAccountNumber(String number) {
        return repository.findByAccountNumber(number);
    }

    public List<BankAccount> getByAccountType(String type) {
        return repository.findByAccountType(type);
    }

    public boolean existsByAccountNumber(String number) {
        return repository.existsByAccountNumber(number);
    }

    public boolean existsByAccountNumberAndIdNot(
            String number, int id) {
        return repository.existsByAccountNumberAndIdNot(number, id);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}
