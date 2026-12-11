
package com.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Testflatwords {

    public static void main(String[] args) {

        List<String> sentences = Arrays.asList(
            "hello world",
            "java stream flatmap"
        );

         sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
            //    .collect(Collectors.toList());
                 .forEach(System.out::println);

      //  System.out.println(words);
    }
}
