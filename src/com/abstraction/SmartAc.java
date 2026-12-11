package com.abstraction;

public class SmartAc extends SmartDevice{
	
	SmartAc(int deviceid,String devicename){
		super(deviceid,devicename);
	}

	@Override
	public void trunon() {
		System.out.println("turn on the AC");
		
	}

	@Override
	public void trunoff() {
		System.out.println("turn off the AC");
		
	}

}
