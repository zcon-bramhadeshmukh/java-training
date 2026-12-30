package com.example.jdbctemplate.controller;

import com.example.jdbctemplate.entity.Account;
import com.example.jdbctemplate.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    public record TransferRequest(Long fromId, Long toId, BigDecimal amount) {}

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Optional<List<Account>>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestBody TransferRequest request) {
        service.transfer(request.fromId(), request.toId(), request.amount());
        return ResponseEntity.ok("Transfer successful");
    }
}