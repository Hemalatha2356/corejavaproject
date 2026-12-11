package com.collections1;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestMapDemo1 {

	public static void main(String[] args) {
		Map<String,String> map= new HashMap<>();
		
		map.put("AP", "Andhra Pradesh");
		map.put("TG", "Telangana");
		map.put("KA", "Karnataka");
		map.put("TN", "Tamil Nadu");
		map.put("KL", "Kerala");
		map.put("MH", "Maharashtra");
		map.put("UP", "Uttar Pradesh");
		map.put("MP", "Madhya Pradesh");
		map.put("RJ", "Rajasthan");
		map.put("GJ", "Gujarat");
		map.put("AP", "Amaravathi");
		System.out.println(map);
		
//		Set<Entry<String,String>> entries = map.entrySet();
//		
//		System.out.println(entries);
//		
//		for(Entry<String,String> entry:entries) {
//			System.out.println(entry.getKey()+ "-" + entry.getValue() );
//		}
		System.out.println("_________________________");
		//the previous value associated with key, or null if there was no mapping for key. (A null return can also indicate that the
		//map previously associated null with key, if the implementation supports null values.)
		System.out.println(map.put("MN", "Manipur"));//null
		System.out.println(map.put("TN","chennaei"));//thamilnadu
		System.out.println(map.containsKey("MD"));
		System.out.println(map.containsValue("Kerala"));
		System.out.println(map.get("MP"));
		System.out.println(map.isEmpty());

	}

}
