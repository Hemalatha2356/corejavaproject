package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class TestDemo1 {

    public static void main(String[] args) {

        String[] arr = {"hema", "Raja", "siva", "latha"};

        // Array to Collection
        Collection<String> names = new ArrayList<>(Arrays.asList(arr));

        for (String name : names) {
            System.out.println(name);
        }
    }
}