package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class RetainAll {

	public static void main(String[] args) {
		Collection<String> fruits = new ArrayList<>();
		fruits.add("mango");
		fruits.add("apple");
		fruits.add("banana");
		fruits.add("orange");
		fruits.add("grapes");
		fruits.add("papaya");
		
		Collection<String> vegetables = new ArrayList<>();
		
		vegetables.add("potato");
		vegetables.add("tomato");
		vegetables.add("carrot");
		vegetables.add("onion");
		vegetables.add("cabbage");
		vegetables.add("spinach");
		vegetables.add("banana");
		
		fruits.retainAll(vegetables);
		System.out.println(fruits);
		
		
		

	}

}
