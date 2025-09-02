package com.example.banking.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;

    @Entity
	@Table(name = "transaction_history")
	public class TransactionHistory{

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "from_account")
	    private String fromAccount;

	   
		@Column(name = "to_account")
	    private String toAccount;

	    private Double amount;

	    @Column(name = "transaction_time")
	    private LocalDateTime transactionTime;
	    
	    private String type;

	    public String getType() {
			return type;
		}

		public void setType(String type) {
			this.type = type;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getFromAccount() {
			return fromAccount;
		}

		public void setFromAccount(String fromAccount) {
			this.fromAccount = fromAccount;
		}

		public String getToAccount() {
			return toAccount;
		}

		public void setToAccount(String toAccount) {
			this.toAccount = toAccount;
		}

		public Double getAmount() {
			return amount;
		}

		public void setAmount(Double amount) {
			this.amount = amount;
		}

		public LocalDateTime getTransactionTime() {
			return transactionTime;
		}

		public void setTransactionTime(LocalDateTime transactionTime) {
			this.transactionTime = transactionTime;
		}

	}


