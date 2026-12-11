package com.Stringhandlingpraticepro;

public class Testmovedigitend {

	public static void main(String[] args) {
		String str = "a1b2c3d";
		String letter = " ";
		String digit = " ";
		
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(Character.isDigit(ch)) {
				digit=digit+ch;
			}else {
				letter=letter+ch;
			}
		}
		
		System.out.println(letter+digit);

	}

}
