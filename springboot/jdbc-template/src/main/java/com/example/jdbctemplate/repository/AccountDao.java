package com.example.jdbctemplate.repository;

import com.example.jdbctemplate.entity.Account;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AccountDao {

    private final JdbcTemplate jdbcTemplate;

    public AccountDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<Account> findById(Long id) {
        String sql = "SELECT * FROM account WHERE id = ?";
        try {
            Account account = jdbcTemplate.queryForObject(
                    sql,
                    new BeanPropertyRowMapper<>(Account.class),
                    id
            );
            return Optional.ofNullable(account);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    public List<Account> findAll() {
        String sql = "SELECT * FROM account";
        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Account.class)
        );
    }

    public int updateBalance(Account account) {
        String sql = "UPDATE account SET balance = ?, version = version + 1 WHERE id = ? AND version = ?";
        return jdbcTemplate.update(
                sql,
                account.getBalance(),
                account.getId(),
                account.getVersion()
        );
    }
}
