package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestCopyonwriteArrayListDemo {

    public static void main(String[] args) {

        List<Float> a1 = new CopyOnWriteArrayList<>();

        a1.add(5.6F);
        a1.add(5.7F);
        a1.add(5.8F);
        a1.add(5.9F);
        a1.add(5.10F);
        a1.add(5.11F);

        for (Float f : a1) {
            System.out.println(f);
            a1.add(5.12F);
        }

        Iterator<Float> itr = a1.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        for (int i = 0; i < a1.size(); i++) {
            System.out.println(a1.get(i));
        }

        System.out.println(a1);
    }
}