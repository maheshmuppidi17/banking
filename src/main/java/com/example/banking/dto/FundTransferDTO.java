package com.example.banking.dto;

public class FundTransferDTO {
	  private String fromAccount;
	    private String toAccount;
	    private Double amount;
	    private String type;
	    
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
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
	    
}
