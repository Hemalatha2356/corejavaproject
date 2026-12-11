package com.abstraction;

public class Smartfan extends SmartDevice{
	
	Smartfan(int deviceid,String devicename){
		super(deviceid, devicename);
	}

    

	@Override
	public void trunon() {
		System.out.println("turn on the fan");
		
	}

	@Override
	public void trunoff() {
		System.out.println("turn off the fan");
		
	}

}
