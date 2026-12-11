package com.multithreading;


public class Student extends Thread{
	
	String name;
	int attendence;
	
	

	public Student(String name, int attendence) {
		super();
		this.name = name;
		this.attendence = attendence;
	}
	
	public void run() {
		System.out.println("Student name : " + name);
		System.out.println("attendence % " + attendence);
	}



	public static void main(String[] args) {
		
		Student s1 = new Student("Hema", 90);
		Student s2 = new Student("Kavya",88);
		Student s3 = new Student("SivaReddy",89);
		
		s1.start();
		s2.start();
		s3.start();
		
		

	}

}
