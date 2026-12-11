package com.abstraction;

public class TestSmartDevices {

	public static void main(String[] args) {
		
		SmartLight s = new SmartLight(101,"living light");
		
		Smartfan s1 = new Smartfan(102,"fanon");
		
		SmartAc s2 = new SmartAc(103,"smartAc");
		
		System.out.println("smart light");
		s.trunon();
		s.trunoff();

        System.out.println();

		System.out.println("smartfan");
		s1.trunon();
		s1.trunoff();

        System.out.println();

		
		System.out.println("smartAc");
		s2.trunon();
		s2.trunoff();

	}

}
