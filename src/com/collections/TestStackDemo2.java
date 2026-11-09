package com.collections;

import java.util.Stack;

public class TestStackDemo2 {

	public static void main(String[] args) {
		
		Stack<Integer> ss = new Stack<>();
		ss.push(10);
		ss.push(20);
		ss.push(30);
		ss.push(20);
		ss.push(40);
		System.out.println(ss);
		 // 2. Check whether 20 exists
        System.out.println("20 exists: " + ss.contains(20));

		//remove the element in 20
		ss.remove(Integer.valueOf(20));
		System.out.println(ss);
		System.out.println(ss.pop());
//		System.out.println(ss.pop());
//		System.out.println(ss.pop());
		System.out.println("After all mofications" + ss);

	}

}
