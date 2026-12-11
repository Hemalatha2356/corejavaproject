package com.Stringhandling;
// max occureance of the given String

//java --> a
//aabbccc --> c
import java.util.Scanner;

public class TestMathocuureance {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String : ");
		String str = sc.next();
		
		int[] arr = new int[127];
		for(int i=0;i<str.length();i++) {
			arr[str.charAt(i)]=arr[str.charAt(i)]+1;
			
		}
		int max=-1;
		char maxChar = ' ';
		for(int i=0;i<str.length();i++) {
			if(arr[str.charAt(i)]>max) {
				max = arr[str.charAt(i)];
				maxChar = str.charAt(i);
			}
		}
		
		System.out.println("max occureance of the string : " + maxChar);
	}

}
