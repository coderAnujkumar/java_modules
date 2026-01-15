package org.ycpait.bankapp;

import org.ycpait.bankapp.entity.Account;

public class BankApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account a=new Account(5000);
//		a.withdraw(500);
//		
//		a.deposit(3891);
//		System.out.println(a);
		
		Thread Wife=new Thread(()->a.withdraw(1000));
		Wife.setName("wife");
		
		Thread husband=new Thread(()->a.deposit(1000));
		husband.setName("husband");
		Wife.start();
		husband.start();
		
	}

}
