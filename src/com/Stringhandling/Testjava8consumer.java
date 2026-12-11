package com.Stringhandling;
import java.util.function.Consumer;
import java.util.function.Supplier;
public class Testjava8consumer {
    public static void main(String[] args) {
    	System.out.println("main method started!!");
    	    Supplier<String> s1 = () -> {
    	    	String s = new String("java8 is simple");
    	    	return s;
    	    };
    	    Consumer<Integer> c2 = (i) -> {
    	    	System.out.println(i*i*i);
    	    };

        Consumer<String> c1 = (s)-> {
        System.out.println("Welcome too java 8 : mr" + s);
        System.out.println(s.toUpperCase());
        };

        c1.accept("Hema");
    }
}