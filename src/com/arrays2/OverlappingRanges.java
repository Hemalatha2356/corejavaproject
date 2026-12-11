package com.arrays2;

public class OverlappingRanges {

	public static void main(String[] args) {
		
		 int[][] ranges = { {1, 6},{2, 3}, {0, 5},{1, 8}};
		
		
		
		for(int i=0;i<ranges.length;i++) {
			if(i==ranges.length-1) {
				
				System.out.println("0");
				
			}else {
				int currentstart = ranges[i][0];
				int currentend = ranges[i][1];
				
				int nextstart = ranges[i+1][0];
				int nextend = ranges[i+1][1];
				
				if(nextstart >= currentstart && nextend <= currentend) {
					System.out.println("1");
				}else {
					System.out.println("0");
				}
			}
		}
		
	}

}
