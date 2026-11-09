package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

public class TestDemo3iterator {

	public static void main(String[] args) {
		Collection<String> names = new ArrayList<>();
		
		names.add("kavya");
		names.add("hema");
		names.add("mani");
		names.add("soumya");
		names.add("kari");
		names.add("kavyasri");
		
		//converting collections to Array
		Object[] objs = names.toArray();
		for(Object ob : objs) {
			System.out.println(ob);
		}
		
		
	
		
		System.out.println(names);
		
		System.out.println("************************");

		for (String name : names) {
		    System.out.println(name);
		}
		
		System.out.println("************************");
		
		 Iterator<String> itr = names.iterator();
		 
		 while(itr.hasNext()) {
		//	 System.out.println(itr.next());
			 
			 String name = itr.next();
			 if(name.equals("kari")) {
				 itr.remove();
			 }
			 
		 }
		 
		 System.out.println(names);

		
		

	}

}
