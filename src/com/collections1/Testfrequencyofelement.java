package com.collections1;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class Testfrequencyofelement {

	public static void main(String[] args) {
		
		int[] arr = {1, 2, 2, 3, 1, 4, 3};
		
		Map<Integer,Integer> map = new HashMap<>();
		
		for(int num:arr) {
			if(map.containsKey(num)) {
				map.put(num, map.get(num)+ 1);
			}else {
				map.put(num, 1);
			}
		}
		
		System.out.println(map);
		
		Set<Entry<Integer,Integer>> entries = map.entrySet();
		
		for(Entry<Integer,Integer> entry:entries) {
			System.out.println(entry.getKey()+"-"+entry.getValue());
		}
		
		
		
		
		
		

	}

}
