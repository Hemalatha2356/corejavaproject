package com.Stringhandling;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collections;
// lambda expression with collections -> compartor
public class Testj8lambdaexcoll {

	public static void main(String[] args) {
		
		ArrayList<Integer> a1 = new ArrayList<Integer>();
		
		a1.add(20);
		a1.add(10);
		a1.add(25);
		a1.add(5);
		a1.add(30);
		a1.add(0);
		System.out.println(a1);
		Comparator<Integer> c = (o1,o2) ->(o1<o2) ? -1 : (o1>o2) ? 1:0;
		Collections.sort(a1,c);
		System.out.println(a1);
		

	}

}
