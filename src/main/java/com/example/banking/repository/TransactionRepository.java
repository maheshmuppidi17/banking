package com.example.banking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.banking.model.TransactionHistory;

public interface TransactionRepository extends JpaRepository<TransactionHistory, Long> {

	 @Query("SELECT t FROM TransactionHistory t " +
	           "WHERE (t.fromAccount = :account OR t.toAccount = :account) " +
	           "AND FUNCTION('MONTH', t.transactionTime) = :month " +
	           "AND FUNCTION('YEAR', t.transactionTime) = :year")
	    List<TransactionHistory> findTransactionsByAccountAndMonthYear(
	            @Param("account") String account,
	            @Param("month") int month,
	            @Param("year") int year);
}