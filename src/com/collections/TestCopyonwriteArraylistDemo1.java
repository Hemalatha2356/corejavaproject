package com.collections;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestCopyonwriteArraylistDemo1 {

	public static void main(String[] args) {
		List<String> li = new CopyOnWriteArrayList<>();
		
		li.add("laptop");
		li.add("monitor");
		li.add("mouse");
		li.add("keyboard");
		
		
		System.out.println(li);
		System.out.println("**************old iterator**********************");
		Iterator<String> itr =  li.iterator();
		System.out.println("old iterator");
		li.add("headphones");
		li.remove("mouse");
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		System.out.println("**************new iterator**********************");
		Iterator<String> itr1 =  li.iterator();
	
		while(itr1.hasNext()) {
			System.out.println(itr1.next());
		}
		

	}

}
