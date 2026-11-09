package com.collections;

import java.util.HashSet;
import java.util.Set;

public class TestSet2 {

	public static void main(String[] args) {
		
		int[] arr1 = {10, 20, 30, 40, 50};
		int[] arr2 = {20, 40, 60, 80, 100};
		
		Set<Integer> s1 = new HashSet<>();
		Set<Integer> s2 = new HashSet<>();
		
		for(int i:arr1) {
			s1.add(i);
		}
		System.out.println(s1);
		for(int i:arr2) {
			s2.add(i);
			
		}
		System.out.println(s2);
		
		s1.retainAll(s2);
		System.out.println("common elements : " + s1);
		

	}

}
