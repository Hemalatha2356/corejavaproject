package com.abstraction;

public interface Animal {
	public static final String  ORG_NAME="Vcube-PET-Strore";
	public abstract void sound();
	public void walk();
	void eat();
	//abstract methods do not specify a body
	//void sound(){
	//}

}
