package com.example.exception.service;

import com.example.exception.entity.Account;
import com.example.exception.exception.BankException;
import com.example.exception.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Account> findAll() {
        return repository.findAll();
    }

    @Transactional
    public void transfer(Long fromId, Long toId, BigDecimal amount) {
        if (amount == null || amount.signum() <= 0)
            throw new BankException(400, "Amount must be positive");
        if (fromId == null || toId == null || fromId.equals(toId))
            throw new BankException(400, "Provide two different account ids");

        Account from = find(fromId);
        from.withdraw(amount);

        Account to = find(toId);
        to.deposit(amount);
    }

    private Account find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BankException(404, "Account not found: " + id));
    }
}