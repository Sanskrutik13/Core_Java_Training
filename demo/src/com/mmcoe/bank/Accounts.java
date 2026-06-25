package com.mmcoe.bank;

public class Accounts {
    private double balance;
    private double overdraft;
    
    
	public Accounts() {
		
	}

	public Accounts(double balance) {
		this.balance = balance;
		overdraft=10000;
		
	}
	
	public void deposite(double amount) {
		overdraft+=amount;
		if(overdraft>10000) {
			balance+=overdraft-10000;
			overdraft=10000;
		}
//		if(amount>0) {
//			balance+=amount;
//			System.out.println(amount+"amount deposited susscefully");
//		}
//		else {
//			System.out.println("inavalid deposite amount");
//		}
	}
	
	public void withdraw(double amount) throws BalanceException{
		
		if(amount<=(balance+overdraft)) {
			balance-=amount;
			if(balance<0) {
				overdraft+=balance;
				balance=0;
			}
		}
		else {
			throw new BalanceException("insufficient balance");
		}
//		if(amount>0 && amount<=balance+overdraft) {
//			balance-=amount;
//			System.out.println(amount+"withdraw susscefully");
//		}
//		else {
//			System.out.println("failed to withdraw");
//		}
	}


	@Override
	public String toString() {
		return "Accounts [balance=" + balance + ", overdraft=" + overdraft + "]";
	}
	
	
    
}
