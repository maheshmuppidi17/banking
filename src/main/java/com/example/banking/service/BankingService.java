package com.example.banking.service;

import com.example.banking.dto.BankingDebitRequest;
import com.example.banking.dto.BankingVerifyRequest;

public interface BankingService {
	
	 boolean verify(BankingVerifyRequest request);
	    boolean debit(BankingDebitRequest request);

}
