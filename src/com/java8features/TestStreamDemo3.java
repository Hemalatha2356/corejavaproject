package com.java8features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//filter method executing -->predicate
//map method expecting --> function
//foreach method expecting -->consumer
public class TestStreamDemo3 {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,2,3,4,5);
		
		numbers.stream().map(n->n*n)
		                .forEach(System.out::println);
		
		List<String> names = Arrays.asList("Hema","siva","raja","Reddys");
		names.stream().map(String::toUpperCase)
		              .forEach(System.out::println);
		
		List<String> l1  =Arrays.asList("A","B","C");
		List<String> l2  =Arrays.asList("D","E","F");
		List<String> l3  =Arrays.asList("G","H","I");
		List<List<String>> nestedList = Arrays.asList(l1,l2,l3);
		List<String> li = nestedList.stream()
		          .flatMap(List::stream)
		          .collect(Collectors.toList());
		System.out.println(li);
		
		
		
		

	}

}
