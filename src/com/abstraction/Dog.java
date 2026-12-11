package com.abstraction;
//implemented class from animal interface
public class Dog implements Animal{
	@Override
	public void sound() {
		System.out.println("dog sounds like bow bow!!");
	
	}
	@Override
	public void eat() {
		System.out.println("dog mostly eat in nin veg");
	}
	@Override
	public void walk() {
		System.out.println("dog can walk and run");
	}
	
	

}
