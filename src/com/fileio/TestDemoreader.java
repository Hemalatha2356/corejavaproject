package com.fileio;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestDemoreader {

	public static void main(String[] args) throws IOException{
		System.out.println("main method started");
		
		File f = new File("C:\\Users\\A.Hemalatha\\OneDrive\\Desktop\\javac\\student.txt");
        
		try(FileReader fr = new FileReader(f)){;
		int i = fr.read();
		while(i!=-1) {
			System.out.println((char)i);
			i=fr.read();
			
		}
		}
	}
}
