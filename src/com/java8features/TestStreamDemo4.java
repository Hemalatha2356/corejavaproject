package com.java8features;

import java.util.Arrays;
import java.util.List;

public class TestStreamDemo4 {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(50,10,40,20,30);
		Integer min = numbers.stream()
				             .min(Integer::compareTo)
				             .get();
		System.out.println(min);
	}

}
