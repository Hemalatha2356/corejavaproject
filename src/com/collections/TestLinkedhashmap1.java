package com.collections;

import java.security.KeyStore.Entry;
import java.util.HashMap;
import java.util.Map;

public class TestLinkedhashmap1 {

	public static void main(String[] args) {
		HashMap<String,Integer> map1 = new HashMap<>();
		
		map1.put("a", 5);
		map1.put("b", 3);
		HashMap<String,Integer> map2 = new HashMap<>();
		
		map2.put("b", 4);
		map2.put("c", 6);
		
		for(Map.Entry<String, Integer> entry:map2.entrySet()) {
			
			map1.merge(entry.getKey(),entry.getValue(),Integer::sum);
			
		}
		
		System.out.println(map1);
		
		

	}

}
