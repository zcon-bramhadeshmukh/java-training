package com.example.jdbcclient.service;

import com.example.jdbcclient.entity.Account;
import com.example.jdbcclient.exception.BankException;
import com.example.jdbcclient.repository.AccountDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountDao repository;

    @Transactional(readOnly = true)
    public Optional<List<Account>> findAll() {
        return repository.findAll();
    }

    @Transactional
    public void transfer(Long fromId, Long toId, BigDecimal amount) {
        if (amount == null || amount.signum() <= 0)
            throw new BankException(400, "Enter valid amount");
        if (fromId == null || toId == null || fromId.equals(toId))
            throw new BankException(400, "Provide two appropriate account ids");

        Account from = find(fromId);
        from.withdraw(amount);
        save(from);

        Account to = find(toId);
        to.deposit(amount);
        save(to);
    }
    private void save(Account account) {
        if (repository.updateBalance(account) == 0) {
            throw new BankException(409, "Account was modified, please retry");
        }
    }

    private Account find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BankException(404, "Account not found: " + id));
    }
}