package com.arrays2;
public class Permutation {
	
	static void permutation(int[] arr, int index) {
		
		if(index == arr.length) {
			for(int i=0;i<arr.length;i++) {
				System.out.println(arr[i] + " ");
			}
			
			System.out.println();
			return;
			
		}
		
		int temp=0;
        for(int i=index;i<arr.length;i++) {
			temp=arr[index];
			arr[index]=arr[i];
			arr[i]=temp;
			
			permutation(arr, index + 1);
			
		}    
	}
	public static void main(String[] args) {
		
		
		
	}

}
