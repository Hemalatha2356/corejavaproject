package com.collections;

import java.util.SortedSet;
import java.util.TreeSet;

public class TestSortedset {

	public static void main(String[] args) {
		SortedSet<Integer> ss = new TreeSet<>();
	//	ss.add(null);java.lang.NullPointerException
		ss.add(3);
		ss.add(5);
		ss.add(9);
		ss.add(2);
		ss.add(1);
		ss.add(8);
		System.out.println(ss);
		System.out.println(ss.first());
		System.out.println(ss.last());
		System.out.println(ss.headSet(4));
		System.out.println(ss.tailSet(4));
	}

}
