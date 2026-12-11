package com.abstraction1;

public  class SavingsAccount extends BankAccountabs{
	double balance = 10000.00;

	@Override
	public void deposite(double amount) {
		hello();
		System.out.println("your deposite amount is : " + amount);
		balance = balance+amount;
		checkBalance();
	}

	@Override
	public void withdraw(double amount) {
		hello();
		System.out.println("your withdraw amount is : " + amount);
		if(amount<=balance) {
			balance=balance-amount;
			checkBalance();
		}else {
			System.out.println("in sufficient balance : " + balance);
		}
		
		
	}

	@Override
	public void checkBalance() {
		
		System.out.println("the current balance is : " + balance);
		
	}

	
	@Override
	public void hello() {
		System.out.println("good morning have a nice day");
	}

	


}
