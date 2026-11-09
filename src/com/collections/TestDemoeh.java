package com.collections;

import java.util.ArrayList;
import java.util.Collection;
//how to calculate the hashcode
//31*hashcode+elment
//31*1+hashcode element

//equals
//hashcode
//iteration

//isempty
//retainall
//toarray

public class TestDemoeh {

	public static void main(String[] args) {
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(10);
		c1.add(20);
		System.out.println(c1);
		Collection<Integer> c2 = new ArrayList<>();
		c2.add(10);
		c2.add(20);
		System.out.println(c2);
		
		System.out.println(c1.equals(c2));
		
		System.out.println(c1.hashCode());
		System.out.println(c2.hashCode());
		
		
		

	}

}
