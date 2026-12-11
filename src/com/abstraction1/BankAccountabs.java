package com.abstraction1;


//even though anstract class doesnot contain any abstract methods we can keep class as abstract
//but , if a normal class contain abstract method the class must be abstract.
public  abstract class BankAccountabs implements BankAccount{
	BankAccountabs(){
		System.out.println("no-arg construvtor called!!");
	}


//this is called concrete method
	void welcome() {
		System.out.println("welcome to Vcube banking!!");
	}
	
//abstract method from abstract classes	
	public abstract void hello();
//override method from interface
	@Override
	public void deposite(double amount) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void withdraw(double amount) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void checkBalance() {
		// TODO Auto-generated method stub
		
	}

	
	@Override
	public void loanInfo() {
		// TODO Auto-generated method stub
		
	}
	
//in abstract classes you have concrete methods abstract classes,override methods fron interfaces and static methods also

}
