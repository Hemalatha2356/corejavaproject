package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class TestLinkedHashmap {

	public static void main(String[] args) {
		
		HashMap<String,Integer> map1= new HashMap<>();
		
		map1.put("a", 2);
		map1.put("b", 3);
		
		HashMap<String,Integer> map2= new HashMap<>();
		
		map2.put("b", 4);
		map2.put("c", 5);
		
		for(Entry<String, Integer> entry:map2.entrySet()) {
			map1.merge(entry.getKey(), entry.getValue(), (a,b)-> a*b);
		}
		
		System.out.println(map1);
		
		
		
		

	}

}
