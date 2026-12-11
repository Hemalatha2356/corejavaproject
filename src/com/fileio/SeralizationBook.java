package com.fileio;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
class Book implements Serializable {
	private static final long serialVersionUID = 1L;
	transient int bookid = 101;
	String author = "Bruce Eckel";
	String title = "Thinking in Java";
	int price=5000;
}


public class SeralizationBook {
	
	public static void main(String[] args) throws IOException {
		
		System.out.println("main method started");
		Book boo = new Book();
		
		File f = new File("C:\\Users\\A.Hemalatha\\OneDrive\\Desktop\\javac\\book.ser");
		FileOutputStream fos = new FileOutputStream(f);
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		
		oos.writeObject(boo);


	}

}
