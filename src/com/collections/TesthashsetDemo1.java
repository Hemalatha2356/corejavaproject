package com.collections;

import java.util.HashSet;
import java.util.Set;

public class TesthashsetDemo1 {

	public static void main(String[] args) {
		Set<Integer> hs = new HashSet<>();
		hs.add(23);//23%16
		hs.add(17);//57%16
		hs.add(18);//18%16
		hs.add(14);//14%16
		hs.add(6);//6%16
		hs.add(45);//45%16
		hs.add(23);//23%16
		hs.add(8);//8%16
		hs.add(9);//9%16
		hs.add(35);//35%16
		hs.add(33);//33%16
		hs.add(22);//22%16
		hs.add(11);//11%16
		hs.add(12);//12%16
		hs.add(30);//30%16
		System.out.println(hs);
		

	}

}
