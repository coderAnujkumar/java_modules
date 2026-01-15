package com.example;
//1. Class &amp; Object + Constructor
//Write a Java class BankAccount with fields: accountNo, name, balance.
//Tasks:
// Create parameterized constructor
// Implement deposit(), withdraw(), display() methods
// Write main() to create 2 accounts and perform operations.



public class BanksAccount {
	
		private int accountNo;
		private String name ;
		private int balance;
		
		
		public int getAccountNo() {
			return accountNo;
		}
		public BanksAccount(int accountNo, String name, int balance) {
			super();
			this.accountNo = accountNo;
			this.name = name;
			this.balance = balance;
		}
		public void setAccountNo(int accountNo) {
			this.accountNo = accountNo;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getBalance() {
			return balance;
		}
		public void setBalance(int balance) {
			this.balance = balance;
		}
		 public void deposit(int amount) {
		        if (amount > 0) {
		            balance = balance + amount;
		            System.out.println("Deposited: " + amount);
		        } else {
		            System.out.println("Invalid deposit amount");
		        }
		    }

		    // Withdraw method
		    public void withdraw(int amount) {
		        if (amount > 0 && amount <= balance) {
		            balance = balance - amount;
		            System.out.println("Withdrawn: " + amount);
		        } else {
		            System.out.println("Insufficient balance or invalid amount");
		        }
		    }

		public void display() {
		    System.out.println("BankAccount [accountNo=" + accountNo +
		                       ", name=" + name +
		                       ", balance=" + balance + "]");
		}

		@Override
		public String toString() {
			return "BankAccount [accountNo=" + accountNo + ", name=" + name + ", balance=" + balance + "]";
		}
		
		
	}
	

