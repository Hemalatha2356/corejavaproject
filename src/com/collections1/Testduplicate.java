package com.collections1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Testduplicate {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 2, 4, 1, 5};
		Map<Integer,Integer> map = new HashMap<>();
		
		for(int num:arr) {
			map.put(num, map.getOrDefault(num, 0)+1);
		}
		
		System.out.println(map);
		
		List<Integer> duplicates = new ArrayList<>();
		
		Set<Entry<Integer,Integer>> entries = map.entrySet();
		for(Entry<Integer,Integer> entry:entries) {
			
			if(entry.getValue()>1) {
				duplicates.add(entry.getKey());//1 >1 
			}
		}
		
		System.out.println("duplicate elements are : " + duplicates);
		

	}

}
