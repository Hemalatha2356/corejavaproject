package com.abstraction1;

public class TestBankAccount {
	
	//in normal class we conot create the abstract classes

	public static void main(String[] args) {
		
		System.out.println("welcome to Vcube banking Acount");
		//Cannot instantiate the type BankAccount
	//	BankAccount b1 = new BankAccount();
		//Cannot instantiate the type BankAccountabs
		//BankAccountabs abs = new BankAccountabs();
		
		SavingsAccount s = new SavingsAccount();
		s.deposite(20000.00);//upcasting
		s.withdraw(15000);
		
		
		
		
	}
	
}
