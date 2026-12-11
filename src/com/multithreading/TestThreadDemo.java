package com.multithreading;

class jThread1 extends Thread{
	@Override
	public void run() {
		int sum=0;
		for(int i=100;i<=150;i++) {
			System.out.println("j1 : " + i);
			sum=sum+i;
		}
		System.out.println("sum of j1: " + sum) ;
	}
	
}
class jThread2 extends Thread{
	@Override
	public void run() {
		int sum=0;
		for(int i=0;i<=150;i++) {
			System.out.println("j2 : " + i);
			sum=sum+i;
		}
		System.out.println("sum of j2: " + sum) ;
	}
	
}
class jThread3 extends Thread{
	@Override
	public void run() {
		int sum=0;
		for(int i=0;i<=150;i++) {
			System.out.println("j3 : " + i);
			sum=sum+i;
		}
		System.out.println("sum of j3: " + sum) ;
	}
	
}
public class TestThreadDemo {

	public static void main(String[] args) {
		System.out.println("main method started");
		jThread1 j1 = new jThread1();
		jThread2 j2 = new jThread2();
		jThread3 j3 = new jThread3();

		j1.start();
		j2.start();
		j3.start();

	}

}
