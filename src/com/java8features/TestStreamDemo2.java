
package com.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestStreamDemo2 {

    public static void main(String[] args) {

        System.out.println("main method started!!");

        List<String> names =
            Arrays.asList("java", "react", "mysql", "spring");

        List<String> updatednames = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        updatednames.forEach(System.out::println);

        List<Double> salaries =
            Arrays.asList(55000.00, 45000.00, 35000.00, 25000.00);

        List<Double> updateSalaries = salaries.stream()
                .map(i -> i + 5000)
                .filter(a -> a > 30000.00)
                .sorted()
                .collect(Collectors.toList());

        System.out.println(updateSalaries);
    }
}
