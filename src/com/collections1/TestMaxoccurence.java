package com.collections1;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestMaxoccurence {

	public static void main(String[] args) {
		
		int [] arr = {1, 2, 2, 3, 3, 3, 4};
		
		
		Map<Integer,Integer> map=new HashMap<>();
		
		for(int num:arr) {
			map.put(num,map.getOrDefault(num, 0)+1);
		}
		
		System.out.println(map);
		
		Set<Entry<Integer,Integer>> entries = map.entrySet();
	//	int min = Integer.MAX_VALUE;
		int max=0;
		int element=0;
		
		
		for(Entry<Integer, Integer> entry:entries) {
			if(entry.getValue()>max) {
				
				max=entry.getValue();
				element=entry.getKey();
			}
		}
		
		System.out.println(max);
		

	}

}
