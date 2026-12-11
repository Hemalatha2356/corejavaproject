package com.fileio;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeseralizationBook {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		System.out.println("main method started");
		
		File f = new File("C:\\Users\\A.Hemalatha\\OneDrive\\Desktop\\javac\\book.ser");
		FileInputStream fis = new FileInputStream(f);
		ObjectInputStream ois = new ObjectInputStream(fis);
		Book obj = (Book)ois.readObject();
		
		System.out.println(obj.bookid);
		System.out.println(obj.author);
		System.out.println(obj.price);
		System.out.println(obj.title);
		
		System.out.println("main method ended");
		
		ois.close();
		fis.close();

	}

}
