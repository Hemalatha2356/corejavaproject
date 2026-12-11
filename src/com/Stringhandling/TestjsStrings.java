package com.Stringhandling;

import java.util.function.Predicate;

public class TestjsStrings {

	public static void main(String[] args) {
		String[] names = {"virat","Rohit","Dhoni","srikanth","hema","kavya","soumya"};
		Predicate<String> p1 = (s) -> s.contains("t");
		Predicate<String> p2 = (s) -> s.contains("t");
		Predicate<String> p3 = (s) -> s.contains("t");
		Predicate<String> p4 =  p1.and(p2).and(p3);
		
		
		
		for(String name : names) {
			if(p4.test(name)) {
				System.out.println(name);
				
			}
		}

	}

}
