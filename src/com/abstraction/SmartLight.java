package com.abstraction;

public class SmartLight extends SmartDevice{
	
	 SmartLight(int deviceId, String deviceName) {
	        super(deviceId, deviceName);
	 }
	 
	 @Override
	 public void trunon() {
		System.out.println("turn on the light");
		
	 }
	 @Override
	 public void trunoff() {
		System.out.println("turn off the light");
	 }
	 
	 
}
