package com.collections;

import java.util.ArrayList;
import java.util.List;

import java.util.Iterator;

public class TestArrayListDemo1 {

	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(50);
		System.out.println(li);
		System.out.println("**************");
		System.out.println(li.remove(2));
		System.out.println("**************");
		Iterator<Integer> itr = li.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		
		
//		List<String> li = new ArrayList<>();
//		
//		li.add("Apple");
//		li.add("Banana");
//		li.add("Orange");
//		li.add("Mango");
//		System.out.println(li);
//		
//		// Print total number of elements
//        System.out.println("Total elements: " + li.size());

	}

}
