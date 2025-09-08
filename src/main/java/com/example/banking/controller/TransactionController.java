package com.example.banking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.banking.dto.AddMoneyDTO;
import com.example.banking.dto.FundTransferDTO;
import com.example.banking.model.Account;
import com.example.banking.model.TransactionHistory;
import com.example.banking.repository.AccountRepository;
import com.example.banking.repository.TransactionRepository;
import com.example.banking.service.TransferService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransferService transferService;

    @Autowired
    private TransactionRepository transactionRepo;
    
    @Autowired
    private AccountRepository accountRepo;


    @PostMapping("/addMoney")
    public ResponseEntity<String> addMoney(@RequestBody AddMoneyDTO acc) {
        String message = transferService.addMoney(acc);
        return ResponseEntity.ok(message);
    }

    @PostMapping("/transact")
    public ResponseEntity<TransactionHistory> transact(@RequestBody FundTransferDTO dto) {
        TransactionHistory message = transferService.transact(dto);
        return ResponseEntity.ok(message);
    }

    @GetMapping("/statement")
    public ResponseEntity<List<TransactionHistory>> getStatement(
            @RequestParam String account,
            @RequestParam int month,
            @RequestParam int year) {
        List<TransactionHistory> transactions =
                transactionRepo.findTransactionsByAccountAndMonthYear(account, month, year);
        return ResponseEntity.ok(transactions);
    }
    @GetMapping("/balance")
    public ResponseEntity<Double> getBalance(@RequestParam String account) {
        Account acc = accountRepo.findByAccountNumber(account)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        return ResponseEntity.ok(acc.getBalance());
    }
}
