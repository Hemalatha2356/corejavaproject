package com.abstraction1;

import java.util.Scanner;

public class Pssengerbooking {

	public static void main(String[] args) {
		System.out.println("passenger booking System");
		Scanner sc = new Scanner(System.in);
		 System.out.println("Passenger ID:");
	        String passengerid1 = sc.next();

	        System.out.println("Passenger Age:");
	        String passengerage = sc.next();

	        try {

	            int id = Integer.parseInt(passengerid1);
	            int age = Integer.parseInt(passengerage);

	            System.out.println("Passenger ID: " + id);
	            System.out.println("Passenger Age: " + age);

	        } catch (NumberFormatException e) {
	        	    e.printStackTrace();

	            System.out.println("Invalid ID or Age");
	        }
	        
	        System.out.println("seat number");
	        String seatnumber=sc.next();
	        try {
	            System.out.println("seatnumber: " + seatnumber);

	            char ch = seatnumber.charAt(10);

	            System.out.println("Character: " + ch);

	        } catch (StringIndexOutOfBoundsException e) {
	        	e.printStackTrace();
	            System.out.println("Invalid String index");
	        }
	        
	        
	        
	        // 3. Calculate average baggage
	        double totalBaggage = 60;
	        int numberOfPassengers = 3;

	        try {
	            double averageBaggage = totalBaggage / numberOfPassengers;

	            System.out.println("Average baggage: " + averageBaggage);

	        } catch (ArithmeticException e) {
	        	e.printStackTrace();
	            System.out.println("Cannot calculate baggage average");
	        }
	        
	        
	        
	        


	}

}
