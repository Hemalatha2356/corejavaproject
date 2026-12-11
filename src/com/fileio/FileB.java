package com.fileio;

import java.io.FileWriter;
import java.io.IOException;

public class FileB {

	public static void main(String[] args) throws IOException {
		
        System.out.println("main method started");
		
		FileWriter fw = new FileWriter("C:\\Users\\A.Hemalatha\\OneDrive\\Desktop\\javac\\FileB");
		fw.write("java is highlevel");
		fw.write('\n');

		fw.write("java");
		fw.write('\n');

		fw.write("java is platform independent");
		fw.write('\n');
		fw.flush();

	}

}
