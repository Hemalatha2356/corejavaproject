package com.collections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class TestHashsetDemo {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4};
		int[] arr1 = {2,3};
		
		Set<Integer> s1 = new HashSet<>();
		
		for (int i : arr) {
		    s1.add(i);
		}
//		s1.add(1);
//		s1.add(2);
//		s1.add(3);
//		s1.add(4);
//		System.out.println(s1);
		
		boolean result =true;
		
		for(int i:arr1) {
			if(!s1.contains(i)) {
				result=false;
				break;
			}
		}
		
		//System.out.println(s1.containsAll(Arrays.asList(2, 3)));
		System.out.println("Is B a subset of A? : " + result);

	}

}
