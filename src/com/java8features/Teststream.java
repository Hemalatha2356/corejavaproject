
package com.java8features;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Teststream {

    public static void main(String[] args) {

       // List<String> li = new ArrayList<>();
//
//        li.add("Hema");
//        li.add("siva");
//        li.add("raja");
//        li.add("abhi");
//        li.add("boby");
//        li.add("harsha");

        List<String> li = Arrays.asList("soumya","mani","kavya","thriveni");

        List<String> li1 = li.stream()
                .filter(a -> a.contains("h"))
                .sorted()
                .distinct()
                .collect(Collectors.toList());

        System.out.println(li1);
    }
}
