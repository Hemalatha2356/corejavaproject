package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class TestLaptop {

	public static void main(String[] args) {
		Laptop l1 = new Laptop("Intel Graphics", "Delhi", 120000.00);
		Laptop l2 = new Laptop("AMD Radeon", "Hyderabad", 85000.00);
		Laptop l3 = new Laptop("NVIDIA RTX", "Chennai", 95000.00);
		Laptop l4 = new Laptop("Intel UHD", "Mumbai", 65000.00);
		Laptop l5 = new Laptop("AMD Ryzen", "Bangalore", 75000.00);
		Laptop l6 = new Laptop("NVIDIA GTX", "Pune", 90000.00);
		Laptop l7 = new Laptop("Intel Iris", "Delhi", 80000.00);
		Laptop l8 = new Laptop("AMD Radeon", "Kolkata", 70000.00);
		Laptop l9 = new Laptop("NVIDIA RTX", "Hyderabad", 110000.00);
		Laptop l10 = new Laptop("Intel Graphics", "Chennai", 60000.00);
		List<Laptop> LaptopList = new ArrayList<>();
		 LaptopList.add(l1);
		 LaptopList.add(l2);
		 LaptopList.add(l3);
		 LaptopList.add(l4);
		 LaptopList.add(l5);
		 LaptopList.add(l6);
		 LaptopList.add(l7);
		 LaptopList.add(l8);
		 LaptopList.add(l9);
		 LaptopList.add(l10);
		 Collections.sort(LaptopList);
		 for(Laptop l :LaptopList) {
			 System.out.println(l);
		 }
		 
	}

}
