package com.arrays1;

import java.util.Arrays;

public class Kthlargest1 {

	public static void main(String[] args) {
		int [] arr = {34,68,45,23,43,12};
		
		System.out.println("before storing : ");
		System.out.println(Arrays.toString(arr));
		
		int k=6;
		  Arrays.sort(arr);
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		int kthlargest= arr[arr.length-k];
		System.out.println(k + "thlargest : " + kthlargest);
		
		System.out.println("After storing : ");
		System.out.println(Arrays.toString(arr));

	}

}
