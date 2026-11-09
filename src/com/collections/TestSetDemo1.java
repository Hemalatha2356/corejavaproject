package com.collections;

import java.util.HashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class TestSetDemo1 {

	public static void main(String[] args) {
		SortedSet ss1 = new TreeSet();
		//java.lang.ClassCastException:
		ss1.add(5);
		ss1.add(15);
		ss1.add("one");
		System.out.println(ss1);
		Set<Integer> ss = new HashSet<>();
		ss.add(3);//3%16
		ss.add(38);//38%16
		ss.add(32);
		ss.add(45);
		ss.add(72);
		ss.add(16);
		ss.add(18);
		System.out.println(ss);
		Set<String> s = new HashSet<>();
		s.add("J2SE");
		s.add("J2EE");
		s.add("J2ME");
		s.add("J2ME");
		s.add("DAO");
		s.add("SQL");
		s.add(null);
		//set is not follwed the inection order it follows the hashcode values
		System.out.println(s);

	}

}
