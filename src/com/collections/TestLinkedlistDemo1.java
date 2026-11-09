package com.collections;

import java.util.LinkedList;
import java.util.List;

public class TestLinkedlistDemo1 {

	public static void main(String[] args) {
		List<Integer> li = new LinkedList<>();
		
		li.add(10);
		li.add(3);
		li.add(65);
		li.add(11);
		li.add(19);
		li.add(12);
		li.add(100);
		li.add(11);
		li.add(13);
		li.add(15);
//		li.addFirst(5);
//		li.addLast(50);
//		li.set(1, 50);
//		li.getFirst();
//		li.size();
	//	li.isEmpty();
		li.clear();
		System.out.println(li);
		
		

	}

}
