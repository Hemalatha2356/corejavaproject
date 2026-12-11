package com.fileio;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileC {

	public static void main(String[] args) throws IOException {
		 System.out.println("main method started");

	        FileReader fr1 = new FileReader(
	            "C:\\Users\\A.Hemalatha\\OneDrive\\Desktop\\javac\\FileA"
	        );

	        FileReader fr2 = new FileReader(
	            "C:\\Users\\A.Hemalatha\\OneDrive\\Desktop\\javac\\FileB"
	        );

	        FileWriter fw = new FileWriter(
	            "C:\\Users\\A.Hemalatha\\OneDrive\\Desktop\\javac\\FileC",true
	        );

	        int ch;

	        // Reading FileA and writing into FileC
	        while ((ch = fr1.read()) != -1) {
	            fw.write(ch);
	        }

	        // Reading FileB and writing into FileC
	        while ((ch = fr2.read()) != -1) {
	            fw.write(ch);
	        }
	        

	        fw.flush();

	        fr1.close();
	        fr2.close();
	        fw.close();

	        System.out.println("FileA and FileB contents copied into FileC");

	}

}
