package com.java8features;

import java.util.Optional;

public class Testoptionalclass {

	public static void main(String[] args) {
		String name = null;

	//	System.out.println(name.length());
		 Optional<String> name1 = Optional.ofNullable(null);

	        System.out.println(name1.orElse("java"));
	}

}
