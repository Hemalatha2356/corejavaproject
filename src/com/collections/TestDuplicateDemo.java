package com.collections;

import java.util.HashSet;
import java.util.Set;

public class TestDuplicateDemo {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 2, 4, 1};
		
		Set<Integer> num = new HashSet<>();
		Set<Integer> duplicate = new HashSet<>();
		for(int arr1:arr) {
			if((!num.add(arr1))) {
				duplicate.add(arr1);
			}
		}
		System.out.println("duplicate elements are : " + duplicate);

	}

}
