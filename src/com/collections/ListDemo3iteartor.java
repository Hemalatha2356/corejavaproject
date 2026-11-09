package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListDemo3iteartor {

	public static void main(String[] args) {
		
		List<String> names = new ArrayList<>();
		names.add("Java");
		names.add("Advanced Java");
		names.add("Spring");
		names.add("Spring Boot");
		names.add("React");
		names.add("JavaScript");
		names.add("Bootstrap");
		System.out.println(names);
		
System.out.println("************************************");
	Iterator<String> itr = names.iterator();

	while (itr.hasNext()) {
	    System.out.println(itr.next());
	}
	System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
	//listiterator
	
	ListIterator<String> it =names.listIterator();
	
	// First move forward
	while (it.hasNext()) {
	    it.next();
	}
	
	while (it.hasPrevious()) {
	    System.out.println(it.previous());
	}

	}

}
