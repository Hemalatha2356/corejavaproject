package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class TestLinkedhashmap2 {

	public static void main(String[] args) {
		
		Map<String, Integer> map1 = new HashMap<>();
		map1.put("Java", 50);
		map1.put("Python", 30);

		Map<String, Integer> map2 = new HashMap<>();
		map2.put("Java", 20);
		map2.put("SQL", 40);
		
		for(Entry<String,Integer>entry:map2.entrySet()) {
			map1.merge(entry.getKey(), entry.getValue(), (a,b)->(a-b));
			
		}
		
		System.out.println(map1);

	}

}
