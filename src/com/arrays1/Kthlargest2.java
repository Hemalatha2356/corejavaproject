package com.arrays1;
import java.util.Scanner;
public class Kthlargest2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter k value : " );
		int k = sc.nextInt();
		int [] arr = {69,34,23,12,67,45};
		
		
		
		int largest=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>largest) {
				largest = arr[i];
			}
			
		}
		
		
		//remaing largest values are
		
		for(int count=2;count<=k;count++) {
			int currentlargest=0;
			for(int i=0;i<arr.length;i++) {
				if(arr[i]>currentlargest&&arr[i]<largest) {
					currentlargest=arr[i];
				}
			}
			largest=currentlargest;
		
		}
		System.out.println(k + " largest : " + largest);

	}

}
