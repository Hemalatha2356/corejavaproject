package com.abstraction;

public abstract class SmartDevice {
	
	int deviceid;
	String devicename;
	SmartDevice(int deviceid, String devicename){
		this.deviceid=deviceid;
		this.devicename=devicename;
	}
	
	public abstract void trunon();
	public abstract void trunoff();

	
	

}
