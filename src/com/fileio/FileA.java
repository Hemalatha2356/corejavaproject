package com.fileio;

import java.io.FileWriter;
import java.io.IOException;

public class FileA {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		
		FileWriter fw = new FileWriter("C:\\Users\\A.Hemalatha\\OneDrive\\Desktop\\javac\\FileA");
		
		fw.write("java is very simple by srikanth");
		fw.write('\n');
		fw.write("java is easy");
		fw.write('\n');
		fw.write("java is robust");
		fw.write('\n');
		fw.flush();
		
		
		



	}

}
