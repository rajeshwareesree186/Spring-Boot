
package com.example.demo.Controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.DTO.TransactionRequest;
import com.example.demo.Entity.BankAccount;
import com.example.demo.Service.BankAccountService;

@RestController
@RequestMapping("/api/accounts")
public class BankAccountController {

    private final BankAccountService service;

    public BankAccountController(BankAccountService service) {
        this.service = service;
    }

    @PostMapping
    public BankAccount create(@RequestBody BankAccount account) {
        return service.create(account);
    }

    @GetMapping
    public List<BankAccount> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public BankAccount getById(@PathVariable int id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public BankAccount update(
            @PathVariable int id,
            @RequestBody BankAccount account) {
        return service.update(id, account);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Account deleted successfully";
    }

    @GetMapping("/number/{accountNumber}")
    public BankAccount getByAccountNumber(
            @PathVariable String accountNumber) {
        return service.getByAccountNumber(accountNumber);
    }

    @GetMapping("/type/{accountType}")
    public List<BankAccount> getByAccountType(
            @PathVariable String accountType) {
        return service.getByAccountType(accountType);
    }

    @PutMapping("/{id}/deposit")
    public BankAccount deposit(
            @PathVariable int id,
            @RequestBody TransactionRequest request) {
        return service.deposit(id, request.getAmount());
    }

    @PutMapping("/{id}/withdraw")
    public BankAccount withdraw(
            @PathVariable int id,
            @RequestBody TransactionRequest request) {
        return service.withdraw(id, request.getAmount());
    }
}
