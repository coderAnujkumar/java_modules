package org.ycpait.bankapp.entity;

public class Account {
	private int balance;
	public Account(int balance) {
		super();
		this.balance = balance;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	
	synchronized public void withdraw(int amount) 
	{
		System.out.println(this.balance +"check balance by "+ Thread.currentThread().getName());
		this.balance=this.balance-amount;
		try {
			wait();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//		try {
//			Thread.sleep(5000);
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		System.out.println(this.balance+"check balance by "+ Thread.currentThread().getName());

	};
	
	synchronized public void deposit(int amount) 
	{
		System.out.println(this.balance+"check balance by "+ Thread.currentThread().getName());
		this.balance=this.balance+amount;
		System.out.println(this.balance+"check balance by "+ Thread.currentThread().getName());
		notify();

	};
	
	@Override
	public String toString() {
		return "Account [balance=" + balance + ", getBalance()=" + getBalance();
	}
	

}
