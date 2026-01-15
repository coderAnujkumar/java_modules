package com.example;

public class BankAccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BanksAccount b1=new BanksAccount(4000010,"Anuj",70000);
		b1.display();
		b1.deposit(9000);
		b1.display();
	}

}
