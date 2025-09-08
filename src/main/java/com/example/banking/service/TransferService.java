package com.example.banking.service;

import com.example.banking.dto.AddMoneyDTO;
import com.example.banking.dto.FundTransferDTO;
import com.example.banking.model.TransactionHistory;

public interface TransferService {
    
    TransactionHistory transact(FundTransferDTO dto);  

    String addMoney(AddMoneyDTO acc);

}
