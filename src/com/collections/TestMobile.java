package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {
	
		Mobile m1 = new Mobile("9R", "OnePlus", 40000.00);
		Mobile m2 = new Mobile("iPhone 15", "Apple", 65000.00);
		Mobile m3 = new Mobile("S24", "Samsung", 75000.00);
		Mobile m4 = new Mobile("Narzo 60", "Realme", 18000.00);
		Mobile m5 = new Mobile("Edge 50", "Motorola", 25000.00);
		Mobile m6 = new Mobile("Redmi Note 13", "Redmi", 20000.00);
		Mobile m7 = new Mobile("Nord CE 4", "OnePlus", 24000.00);
		Mobile m8 = new Mobile("V30", "Vivo", 35000.00);
		Mobile m9 = new Mobile("15 Pro", "Apple", 120000.00);
		Mobile m10 = new Mobile("A55", "Samsung", 38000.00);
		
		List<Mobile> MobileList = new ArrayList();
		MobileList.add(m1);
		MobileList.add(m2);
		MobileList.add(m3);
		MobileList.add(m4);
		MobileList.add(m5);
		MobileList.add(m6);
		MobileList.add(m7);
		MobileList.add(m8);
		MobileList.add(m9);
		MobileList.add(m10);
		
		Comparator<Mobile> c = new Comparator<Mobile>() {
			
			@Override
			public int compare(Mobile o1, Mobile o2) {
				if(o1.price<o2.price) {
					return 1;
				}else if(o1.price>o2.price){
					return -1;//reverse printed in prices
					
				}else {
					return 0;
				}
				
			}
		};
		Collections.sort(MobileList,c);
		for(Mobile m:MobileList) {
			System.out.println(m);
		}

	}

}
