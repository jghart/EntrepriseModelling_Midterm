package com.example.demo;

/*
 * Name: Joe Kwaku Ghartey Appiah
 * Student ID: N01728254
 */

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    // --- Checking Endpoints ---
    @PostMapping("/checking")
    public Mono<Checking> addChecking(@RequestBody Checking checking) {
        return accountService.createCheckingAccount(checking);
    }

    @GetMapping("/checking")
    public Flux<Checking> getAllChecking() {
        return accountService.getAllCheckingAccounts();
    }

    @PutMapping("/checking/{id}")
    public Mono<Checking> updateChecking(@PathVariable String id, @RequestBody Checking checking) {
        return accountService.updateCheckingAccount(id, checking);
    }

    @DeleteMapping("/checking/{id}")
    public Mono<Void> deleteChecking(@PathVariable String id) {
        return accountService.deleteCheckingAccount(id);
    }

    // --- Savings Endpoints ---
    @PostMapping("/savings")
    public Mono<Savings> addSavings(@RequestBody Savings savings) {
        return accountService.createSavingsAccount(savings);
    }

    @GetMapping("/savings")
    public Flux<Savings> getAllSavings() {
        return accountService.getAllSavingsAccounts();
    }

    @PutMapping("/savings/{id}")
    public Mono<Savings> updateSavings(@PathVariable String id, @RequestBody Savings savings) {
        return accountService.updateSavingsAccount(id, savings);
    }

    @DeleteMapping("/savings/{id}")
    public Mono<Void> deleteSavings(@PathVariable String id) {
        return accountService.deleteSavingsAccount(id);
    }
}
