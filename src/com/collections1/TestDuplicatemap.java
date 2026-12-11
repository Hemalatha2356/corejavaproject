package com.collections1;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestDuplicatemap {

	public static void main(String[] args) {
		String str = "programming";
		
		Map<Character,Integer> map = new HashMap<>();
		
		char [] ch = str.toCharArray();
		
		for(char c:ch) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}else {
				map.put(c, 1);
			}
		}
		System.out.println(map);
		
		Set<Entry<Character,Integer>> entries = map.entrySet();
		
		for(Entry<Character,Integer> entry:entries) {
			if(entry.getValue()>1) {
				System.out.println(entry.getKey() + " - " + entry.getValue());
			}
		}

	}

}
