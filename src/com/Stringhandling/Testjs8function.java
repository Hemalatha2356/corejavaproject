package com.Stringhandling;
import java.util.function.Function;

class Main {
    public static void main(String[] args) {

        Function<Integer, Integer> f = n -> n * 2;

        System.out.println(f.apply(5));
    }
}