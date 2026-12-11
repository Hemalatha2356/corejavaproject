package com.arrays1;

public class Slidingwindow {

	public static void main(String[] args) {
		 int[] arr = {5,7,1,4};
		 
		 int k=2;
		 
		 for(int i=0;i<arr.length;i++) {
			 int sum=0;
			 
			 for(int j=1;j<=k;j++) {
				 sum=sum+arr[(i+j)%arr.length];
			 }
			 
			 System.out.print(sum + " ");
		 }
	}

}
