package com.collections;

import java.util.HashSet;
import java.util.Set;

public class TestSet1 {

	public static void main(String[] args) {
		
		int[] arr1= {1,5,10};
		int[] arr2= {1,4,10};
		int[] arr3= {1,6,10};
		
		Set<Integer> s1 = new HashSet<>();
		Set<Integer> s2 = new HashSet<>();
		Set<Integer> s3 = new HashSet<>();
		
		for(int i:arr1) {
			s1.add(i);
		}
		System.out.println(s1);

		for(int i:arr2) {
			s2.add(i);
		}
		System.out.println(s2);

		for(int i:arr3) {
			s3.add(i);
		}
		System.out.println(s3);
		s1.retainAll(s2);
		s1.retainAll(s3);
		System.out.println("commom elements are : "+ s1);
		
		

	}

}
