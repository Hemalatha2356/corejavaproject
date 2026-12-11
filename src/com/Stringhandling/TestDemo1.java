package com.Stringhandling;

public class TestDemo1 {

	public static void main(String[] args) {
		String s1 = "Hema";
		String s2 = "Hema";
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		
		String s3 = new String("CSK");
		String s4 = new String("csk");
		System.out.println(s3==s4);
		System.out.println(s3.equals(s4));
		System.out.println(s3.equalsIgnoreCase(s4));
		
		System.out.println("**********************************");
		
		String city = "Hyderabad";
		String city1 = "Hyderabad";
		String city2 = "Hyderabad";
		System.out.println(city==city1);//true
		System.out.println(city1==city2);//true
		
		city2 = "Bangolre";
		System.out.println(city);
		System.out.println(city2);
		System.out.println("****************");
		String city3 = "chenai";
		String city4 = city3;
		

	}

}
