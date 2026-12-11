package com.multithreading;


class Bookmyshow{
	int total_tickets=10;
	
	synchronized void bookmyTicket(String name,int tickets) {
		if(total_tickets>=tickets) {
			System.out.println(tickets + " - Tickets have been Booked sucessfully by " + name);
			
			total_tickets -= tickets;
			System.out.println("The remaining tickets are avaliable : " + total_tickets);
		}else {
			System.out.println("The tickets are sold out !!" + name);
			System.out.println("The remaining tickets are avaliable : " + total_tickets);
		}
	}
	
}

class Customer extends Thread{
	String customername;
	Bookmyshow bms;
	int tickets;
	public Customer(String customername, Bookmyshow bms, int tickets) {
		super();
		this.customername = customername;
		this.bms = bms;
		this.tickets = tickets;
	}
	
	
	@Override
	public void run() {
		bms.bookmyTicket(customername, tickets);
	}
	
	
}
public class TestBookmyShowDemo {
	
	static Bookmyshow bms = new Bookmyshow();

	public static void main(String[] args) {
		System.out.println("Welcome Book my show !! Have fun !!");
		
		Customer c1 = new Customer("Hema",bms,6);
		c1.start();
		
		Customer c2 = new Customer("HemaLatha",bms,4);
		c2.start();
		Customer c3 = new Customer("Siva",bms,6);
		c3.start();

	}

}
