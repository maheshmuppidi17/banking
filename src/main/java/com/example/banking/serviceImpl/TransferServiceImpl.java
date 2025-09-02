package com.example.banking.serviceImpl;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.banking.dto.AddMoneyDTO;
import com.example.banking.dto.FundTransferDTO;
import com.example.banking.model.Account;
import com.example.banking.model.TransactionHistory;
import com.example.banking.repository.AccountRepository;
import com.example.banking.repository.TransactionRepository;
import com.example.banking.service.TransferService;

@Service
public class TransferServiceImpl implements TransferService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private TransactionRepository transactionRepo;

    /**
     * Handles debit (from customer) and credit (to e-commerce) in one transaction.
     */
    @Override
    @Transactional
    
    public String transact(FundTransferDTO dto) {
    
    	    Account fromAcc = accountRepo.findByAccountNumber(dto.getFromAccount())
    	        .orElseThrow(() -> new RuntimeException("From Account not found: " + dto.getFromAccount()));

    	    Account toAcc = accountRepo.findByAccountNumber(dto.getToAccount())
    	        .orElseGet(() -> {
    	            Account newAccount = new Account();
    	            newAccount.setAccountNumber(dto.getToAccount());
    	            newAccount.setBalance(0.0);
    	            return accountRepo.save(newAccount);
    	        });

    	    if (fromAcc.getBalance() - dto.getAmount() < 10000) {
    	        throw new RuntimeException("Insufficient funds. Minimum ₹10,000 balance required.");
    	    }

    	    // Perform debit and credit
    	    fromAcc.setBalance(fromAcc.getBalance() - dto.getAmount());
    	    accountRepo.save(fromAcc);

    	    toAcc.setBalance(toAcc.getBalance() + dto.getAmount());
    	    accountRepo.save(toAcc);

    	    // Save transaction history
    	    TransactionHistory transaction = new TransactionHistory();
    	    transaction.setFromAccount(dto.getFromAccount());
    	    transaction.setToAccount(dto.getToAccount());
    	    transaction.setAmount(dto.getAmount());
    	    transaction.setTransactionTime(LocalDateTime.now());

    	    // Take type from request body if provided, else default
    	    if (dto.getType() != null && !dto.getType().isEmpty()) {
    	        transaction.setType(dto.getType());
    	    } else {
    	        transaction.setType("TRANSFER");
    	    }

    	    transactionRepo.save(transaction);

    	    return "Transfer successful";
    	

    }



    @Override
    public String addMoney(AddMoneyDTO acc) {
        return accountRepo.findByAccountNumber(acc.getAccountNumber())
            .map(existingAccount -> {
                existingAccount.setBalance(existingAccount.getBalance() + acc.getBalance());
                accountRepo.save(existingAccount);

                TransactionHistory transaction = new TransactionHistory();
                transaction.setFromAccount("CASH");
                transaction.setToAccount(acc.getAccountNumber());
                transaction.setAmount(acc.getBalance());
                transaction.setTransactionTime(LocalDateTime.now());

                // Take type from request body if provided, else default
                if (acc.getType() != null && !acc.getType().isEmpty()) {
                    transaction.setType(acc.getType());
                } else {
                    transaction.setType("ADD_MONEY");
                }

                transactionRepo.save(transaction);

                return "Money added successfully.";
            })
            .orElse("Account not found.");
    }

}

