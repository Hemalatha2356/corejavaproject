package com.Stringhandling;

public class TestDemo6 {

	public static void main(String[] args) {
		TestDemo6 t1 = new TestDemo6();
		int a=0x2bfa4f27;
		System.out.println(a);
		System.out.println(t1);
		System.out.println(t1.hashCode());
		String s = new String("AB");
		
		System.out.println(s);
		System.out.println(s.hashCode());
		
		System.out.println("********************************");
		String s1 = "java is always is simple";
		
		System.out.println(s1.indexOf('a',s1.indexOf('a')+1));
		System.out.println(s1.indexOf('a'));
		System.out.println(s1.lastIndexOf('a'));
	}

}
