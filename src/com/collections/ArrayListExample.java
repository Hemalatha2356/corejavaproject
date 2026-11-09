package com.collections;

import java.util.Collection;
import java.util.ArrayList;

public class ArrayListExample {

    public static void main(String[] args) {
//colletion is a raw type
    	//Collection is a raw type. References to generic type Collection<E> should be parameterized
        Collection<Integer> c = new ArrayList<>();
        
        c.add(10);
        c.add(15);
        c.add(12);
        c.add(7);
        c.add(32);
        c.add(19);
        c.add(11);
        c.add(15);
        
        System.out.println(c);
        
        Collection<String> names = new ArrayList<>();
        
        names.add("kavya");
        names.add("hema");
        names.add("latha");
        names.add("mani");
        names.add("Siva Reddy");
        names.add("Raja Reddy");
        
        System.out.println(names);
        
        
        
        
        

    }
}