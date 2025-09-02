package com.example.banking.service;

import com.example.banking.dto.AddMoneyDTO;
import com.example.banking.dto.FundTransferDTO;

public interface TransferService {
	
    String transact(FundTransferDTO dto);

	String addMoney(AddMoneyDTO acc);


}
