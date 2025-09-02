package com.example.banking.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.banking.dto.BankingDebitRequest;
import com.example.banking.dto.BankingVerifyRequest;
import com.example.banking.model.Account;
import com.example.banking.repository.AccountRepository;
import com.example.banking.service.BankingService;

import org.springframework.transaction.annotation.Transactional;

@Service
public class BankingServiceImpl implements BankingService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public boolean verify(BankingVerifyRequest request) {
    	System.out.println("✅ Received Account Number: " + request.getAccountNumber());
        return accountRepository.findByAccountNumber(request.getAccountNumber())
                .filter(acc -> acc.getBalance() >= request.getAmount())
                .isPresent();
    }

    @Override
    @Transactional
//    public boolean debit(BankingDebitRequest request) {
//    	System.out.println("✅ Received Account Number: " + request.getAccountNumber());
//    	
//        return accountRepository.findByAccountNumber(request.getAccountNumber())
//                .map(account -> {
//                    if (account.getBalance() >= request.getAmount()) {
//                        account.setBalance(account.getBalance() - request.getAmount());
//                        accountRepository.save(account);
//                        return true;
//                    }
//                    return false;
//                })
//                .orElse(false);
//    }
    
    public boolean debit(BankingDebitRequest request) {
        System.out.println("Transfer Request: " + request.getAccountNumber() +
                           " -> " + request.getToAccount());

        // 1. Get source account (fromAccount)
        var fromOpt = accountRepository.findByAccountNumber(request.getAccountNumber());
        if (fromOpt.isEmpty()) {
            throw new RuntimeException("Source account not found: " + request.getAccountNumber());
        }
        var fromAcc = fromOpt.get();

        // 2. Check balance
        if (fromAcc.getBalance() < request.getAmount()) {
            System.out.println("Insufficient funds for " + request.getAccountNumber());
            return false;
        }

        // 3. Get or create destination account
        var toAccOpt = accountRepository.findByAccountNumber(request.getToAccount());
        var toAcc = toAccOpt.orElseGet(() -> {
            System.out.println("Creating new account for: " + request.getToAccount());
            var newAcc = new Account();
            newAcc.setAccountNumber(request.getToAccount());
            newAcc.setBalance(0.0);
            return accountRepository.save(newAcc);
        });

        // 4. Perform transfer
        fromAcc.setBalance(fromAcc.getBalance() - request.getAmount());
        toAcc.setBalance(toAcc.getBalance() + request.getAmount());

        accountRepository.save(fromAcc);
        accountRepository.save(toAcc);

        System.out.println("Transfer successful: " + request.getAmount() +
                           " from " + request.getAccountNumber() +
                           " to " + request.getToAccount());

        return true;
    }

}

