package com.oops1.inheritance;
	class Animal {
	    void eat() {
	        System.out.println("Animal is eating");
	    }
	}
	class Dog extends Animal {

	    void bark() {
	        System.out.println("Dog is barking");
	    }
	}
public class TestDemo1 {
	public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.bark();
	}
}
