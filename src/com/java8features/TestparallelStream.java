package com.java8features;

import java.util.Arrays;
import java.util.List;

public class TestparallelStream {

	public static void main(String[] args) {
		List<String> names =
	            Arrays.asList("Hema","kavya","soumya","latha");

	        names.parallelStream()
	               .forEach(s -> System.out.println(Thread.currentThread() + "-->" + s));

	}

}
