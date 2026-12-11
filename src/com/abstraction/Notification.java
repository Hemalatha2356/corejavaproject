package com.abstraction;

public abstract class Notification {
	void send() {
		
	}
}

class Email extends Notification{
	@Override
	public void send() {
		System.out.println("send mail");
	}	
}

class SMS extends Notification{
	@Override
	public void send() {
		System.out.println("send sms");
	}
}

class WhatsApp extends Notification{
	@Override
	public void send() {
		System.out.println("send whatsapp");
	}
}
