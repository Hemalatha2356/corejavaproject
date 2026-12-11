package com.Stringhandling;

import java.util.Scanner;
import java.util.function.Predicate;

public class Testj8predicate {

	public static void main(String[] args) {
		
		Predicate<Integer> p1 = (t) -> t%2==0;
		System.out.println(p1.test(100));
		System.out.println(p1.test(9));
		
		Predicate<String> p2 = (s) -> s.length()<=35;
		//str.length()<=15 ala ani and conditions ani ee predicate dagara rasatharu
		Predicate<String> p3 = (s) -> s.contains("@gmail.com");
		Predicate<String> p4 = (s) -> s.contains("Vcube");
		Predicate<String> p5 = p2.and(p3).and(p4);
		
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String str = sc.nextLine();
		
		if(p5.test(str)) {
			System.out.println("your name is valid!!");
			
		}else {
			System.out.println("your name is more than 15 characters, can you shorter your name!!");
		}
		
		

	}

}
