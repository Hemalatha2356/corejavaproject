package com.collections1;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TEstmaparrayduplicate {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 2, 4, 1, 5, 3};
		
		Map<Integer,Integer> map = new HashMap<>();
		
		for(int a:arr) {
			if(map.containsKey(a)) {
				map.put(a, map.get(a)+1);
			}else {
				map.put(a, 1);
			}
		}
		
		System.out.println(map);
		
		Set<Entry<Integer,Integer>> entries=map.entrySet();
		
		for(Entry<Integer,Integer> entry:entries) {
			if(entry.getValue()>1) {
				System.out.println(entry.getKey() + " - " + entry.getValue());
			}
		}

	}

}
