package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestDemo2 {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<>();
		boys.add("siva Reddy");
		boys.add("Raja Reddy");
		boys.add("Abhi");
		boys.add("boby");
		boys.add("harsha");
		
//		System.out.println(boys);
		
		Collection<String> girls = new ArrayList<>();
		
		girls.add("Hema");
		girls.add("latha");
		girls.add("kavya");
		girls.add("mani");
		girls.add("soumya");
		girls.add("kari");
		
//		System.out.println(girls);
		
		
	    Collection<String> students = new ArrayList<>();
	    //clear 
		//boys.clear();// remoce all are elments for the collections
		//add all collection
		students.addAll(boys);
		students.addAll(girls);
	//	boys.clear();// it is not printed because it is aleady added in boys
		System.out.println(students);
		students.remove("latha");
		
		System.out.println(students.contains("abhi"));
		System.out.println(students.containsAll(girls));
		
		

	}

}
