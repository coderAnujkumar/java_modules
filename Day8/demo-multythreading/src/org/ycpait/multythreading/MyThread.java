package org.ycpait.multythreading;

public class MyThread extends Thread{
	@Override
	public void run() {
		
		Thread c=Thread.currentThread();
	
		System.out.println("In Run()"+c.getName());
//		System.out.println(c.getPriority());
		
	}
	public static void main(String[] args) {
		MyThread t=new MyThread();
		t.setName("Anuj");
		t.start();
		
		MyThread t2=new MyThread();
		t2.setName("aniket");
		t2.start();
//		t.setPriority(Thread.MAX_PRIORITY);
		System.out.println("In main");
		System.out.println(Thread.currentThread().getName());

		
	
	}

}
