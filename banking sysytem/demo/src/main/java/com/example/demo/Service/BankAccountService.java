
package com.example.demo.Service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.BankAccountDAO;
import com.example.demo.Entity.BankAccount;

@Service
public class BankAccountService {

    private final BankAccountDAO dao;

    public BankAccountService(BankAccountDAO dao) {
        this.dao = dao;
    }

    public BankAccount create(BankAccount account) {

        if (account.getBalance() == null ||
            account.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid balance");
        }

        if (dao.existsByAccountNumber(account.getAccountNumber())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Account number already exists");
        }

        return dao.save(account);
    }

    public List<BankAccount> getAll() {
        return dao.getAll();
    }

    public BankAccount getById(int id) {
        return dao.getById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Account not found"));
    }

    public BankAccount getByAccountNumber(String number) {
        return dao.getByAccountNumber(number)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Account not found"));
    }

    public List<BankAccount> getByAccountType(String type) {
        return dao.getByAccountType(type);
    }

    public BankAccount update(int id, BankAccount account) {

        BankAccount oldAccount = getById(id);

        if (account.getAccountNumber() == null ||
            account.getAccountNumber().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Account number is required");
        }

        if (dao.existsByAccountNumberAndIdNot(
                account.getAccountNumber(), id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Account number already exists");
        }

        if (account.getBalance() == null ||
            account.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid balance");
        }

        oldAccount.setAccountHolderName(account.getAccountHolderName());
        oldAccount.setAccountNumber(account.getAccountNumber());
        oldAccount.setAccountType(account.getAccountType());
        oldAccount.setBranchName(account.getBranchName());
        oldAccount.setBalance(account.getBalance());
        oldAccount.setPhoneNumber(account.getPhoneNumber());
        oldAccount.setAccountStatus(account.getAccountStatus());

        return dao.save(oldAccount);
    }

    public void delete(int id) {
        getById(id);
        dao.delete(id);
    }

    @Transactional
    public BankAccount deposit(int id, BigDecimal amount) {

        BankAccount account = getById(id);

        checkTransaction(account, amount);

        account.setBalance(account.getBalance().add(amount));

        return dao.save(account);
    }

    @Transactional
    public BankAccount withdraw(int id, BigDecimal amount) {

        BankAccount account = getById(id);

        checkTransaction(account, amount);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(amount));

        return dao.save(account);
    }

    private void checkTransaction(
            BankAccount account, BigDecimal amount) {

        if (amount == null ||
            amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Amount must be positive");
        }

        if (!"ACTIVE".equalsIgnoreCase(account.getAccountStatus())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Account is inactive");
        }
    }
}
