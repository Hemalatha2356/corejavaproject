package com.fileio;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
class Employee implements Serializable{
	private static final long serialVersionUID = 1L;

	String username="Hema";
	transient String password="Hema123";
	transient String cvv = "123";
	@Override
	public String toString() {
		return "Employee [username=" + username + ", password=" + password + ", cvv=" + cvv + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
	
}

//seralization in java is a process converting byte stream using objectoutputstream
//the class implement the seralizable then it converts into the bytestream using objectoutstream
public class Seralization01 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		Employee emp = new Employee();
		
		File f = new File("C:\\Users\\A.Hemalatha\\OneDrive\\Desktop\\javac\\Hii.ser");
		FileOutputStream fos = new FileOutputStream(f);
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(emp);

	}

}
