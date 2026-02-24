package com.example.demo;

/*
 * Name: Joe Kwaku Ghartey Appiah
 * Student ID: N01728254
 */

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class AccountService {

    @Autowired
    private CheckingRepository checkingRepository;

    @Autowired
    private SavingsRepository savingsRepository;

    // --- Checking Operations ---
    public Mono<Checking> createCheckingAccount(Checking checking) {
        return checkingRepository.save(checking);
    }

    public Flux<Checking> getAllCheckingAccounts() {
        return checkingRepository.findAll();
    }

    public Mono<Checking> updateCheckingAccount(String id, Checking checking) {
        return checkingRepository.findById(id)
                .flatMap(existingChecking -> {
                    existingChecking.setAccountHolder(checking.getAccountHolder());
                    existingChecking.setBalance(checking.getBalance());
                    existingChecking.setInsufficientFundFee(checking.getInsufficientFundFee());
                    return checkingRepository.save(existingChecking);
                });
    }

    public Mono<Void> deleteCheckingAccount(String id) {
        return checkingRepository.deleteById(id);
    }

    // --- Savings Operations ---
    public Mono<Savings> createSavingsAccount(Savings savings) {
        return savingsRepository.save(savings);
    }

    public Flux<Savings> getAllSavingsAccounts() {
        return savingsRepository.findAll();
    }

    public Mono<Savings> updateSavingsAccount(String id, Savings savings) {
        return savingsRepository.findById(id)
                .flatMap(existingSavings -> {
                    existingSavings.setAccountHolder(savings.getAccountHolder());
                    existingSavings.setBalance(savings.getBalance());
                    existingSavings.setInterestRate(savings.getInterestRate());
                    return savingsRepository.save(existingSavings);
                });
    }

    public Mono<Void> deleteSavingsAccount(String id) {
        return savingsRepository.deleteById(id);
    }
}
