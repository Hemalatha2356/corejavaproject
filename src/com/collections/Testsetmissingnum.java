package com.collections;

import java.util.HashSet;
import java.util.Set;

public class Testsetmissingnum {

	public static void main(String[] args) {
		int[] arr = {1,2,4,6,7};
		Set<Integer> num = new HashSet<>();
		for(int num1:arr) {
			num.add(num1);
		}
		System.out.println("printing numbers");
		System.out.println(num);
		Set<Integer> missing = new HashSet<>();
		
		for(int i=1;i<=7;i++) {
			if(!num.contains(i)) {
				missing.add(i);
			}
		}
		
		System.out.println("missing numbers " + missing);
		

	}

}
