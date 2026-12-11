package com.arrays1;

public class KthLargest {

	public static void main(String[] args) {
		int [] arr = {10,34,78,90,45};
		
		int k=4;
		
		
		
		for(int count=1;count<=k;count++) {
			int largest=arr[0];
			for(int i=0;i<arr.length;i++) {
				if(arr[i]>largest) {
					largest=arr[i];
				}
			}
			System.out.println(count + " largest is " + largest);
			
			for(int i=0;i<arr.length;i++) {
				if(arr[i]==largest) {
					arr[i]=-1;
					break;
				}
			}
		}

        

	}

}
