package com.abstraction;

public class TestNotification {

	public static void main(String[] args) {
		Notification [] notification = { new Email(), new SMS(), new WhatsApp()};
		
		for(Notification n : notification) {
			n.send();
		}

	}

}
