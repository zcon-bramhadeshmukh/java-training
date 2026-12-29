package com.example.jdbcclient.repository;

import com.example.jdbcclient.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AccountDao {

    @Autowired
    private JdbcClient jdbcClient;

    public Optional<Account> findById(Long id) {
        return jdbcClient.sql("select * from account where id = :id")
                .param("id", id)
                .query(Account.class)
                .optional();
    }

    public Optional<List<Account>> findAll(){
        return Optional.of(jdbcClient.sql("select * from account")
                .query(Account.class)
                .list());
    }

    public int updateBalance(Account account) {
        return jdbcClient.sql("update account set balance = ?, version = version + 1 where id = ? and version = ?")
                .param(account.getBalance())
                .param(account.getId())
                .param(account.getVersion())
                .update();
    }
}