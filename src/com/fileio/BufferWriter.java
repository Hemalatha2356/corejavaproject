package com.fileio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferWriter {

	public static void main(String[] args) throws IOException {
		System.out.println("main method strated");
		
		FileWriter fw= new FileWriter("C:\\Users\\A.Hemalatha\\OneDrive\\Desktop\\javac\\java123.txt");
		BufferedWriter bw = new BufferedWriter(fw);
		
		bw.write("java is simple");
		bw.write('\n');
		bw.write("java is robust");
		bw.write('\n');
		bw.write("java is dynamic");
		bw.flush();
		
		System.out.println("main method ended");

	}

}
