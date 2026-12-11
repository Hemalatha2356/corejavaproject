package com.multithreading;

class AudioThread extends Thread{
	@Override
	public void run() {
		Thread.currentThread().setName("audio");
		Thread.currentThread().setPriority(NORM_PRIORITY);
		System.out.println("audio : " + Thread.currentThread().getName());
		System.out.println("audio : " + Thread.currentThread());
		for(int i=0;i<=10;i++) {
			System.out.println("Audio*** : " + i);
		}
	}
}
class VideoThread extends Thread{
	@Override
	public void run() {
		Thread.currentThread().setName("video");
		Thread.currentThread().setPriority(MIN_PRIORITY);
		System.out.println("video : " + Thread.currentThread().getName());
		System.out.println("video : " + Thread.currentThread());
		for(int i=0;i<=10;i++) {
			System.out.println("Video : " + i);
		}
	}
}
class TimerThread extends Thread{
	@Override
	public void run() {
		Thread.currentThread().setName("Timer");
		Thread.currentThread().setPriority(MAX_PRIORITY);
		System.out.println("Timer : " + Thread.currentThread().getName());
		System.out.println("Timer : " + Thread.currentThread());
		for(int i=0;i<=10;i++) {
			System.out.println("Timer : " + i);
		}
	}
}
public class TestDemothread5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("main" + Thread.currentThread());
		
		
		AudioThread at = new AudioThread();
		VideoThread vt = new VideoThread();
	//	TimerThread tt = new TimerThread();
		at.setDaemon(true);
		System.out.println(at.isDaemon());
		at.start();
		vt.start();
	//	tt.start();
		
		System.out.println("main method ended");

	}

}
