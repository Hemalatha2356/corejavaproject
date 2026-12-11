package com.collections1;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Testcountwordfre {

	public static void main(String[] args) {
		
		Map<String,Integer> map=new HashMap<>();
		
		String str = "java python java sql python java";
		String[] words = str.split(" ");
		
		for(String word:words) {
			if(map.containsKey(word)) {
				map.put(word, map.get(word)+1);
				
			}else {
				map.put(word, 1);
			}
		}
		
		System.out.println(map);
		
		Set<Entry<String,Integer>> entries = map.entrySet();
		for(Entry<String,Integer> entry:entries) {
			System.out.println(entry.getKey() + "-" + entry.getValue());
		}
		

	}

}
