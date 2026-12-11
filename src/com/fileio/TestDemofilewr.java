package com.fileio;

import java.io.FileWriter;
import java.io.IOException;

public class TestDemofilewr {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		
		FileWriter fw = new FileWriter("C:\\Users\\A.Hemalatha\\OneDrive\\Desktop\\javac\\Hema123.txt");
		fw.write(65);
		fw.write('\n');
		fw.write('A');
		fw.write('\n');
		fw.write('S');
		
		fw.close();
		
	}

}
