package com.abstraction;

public class TestAnimal {

	public static void main(String[] args) {
		
		//cannot use the objects in interfaces
		//Animal a = new Animal();
		
	//	Lsit<Integer>
		
		System.out.println("**********Dog info****************");
		
		//create an object of a Dog class and stroes into a interface Animal
		//is the process of abstraction with help of upcasting
		Animal d = new Dog();
		d.eat();
		d.walk();
		d.sound();
		System.out.println("*********************************");
		
		//cat class create cheasaru 
		//aa 3 methods implement chesaru same as dog
	

	}

}
