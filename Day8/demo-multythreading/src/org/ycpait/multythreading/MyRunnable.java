package org.ycpait.multythreading;

public class MyRunnable implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("in Run"+Thread.currentThread().getName());
	}
	public static void main(String[] arg) {
		MyRunnable r=new MyRunnable();
		Thread t= new Thread(r);
		Thread t2= new Thread(()->System.out.println("in Run"+Thread.currentThread().getName())); // lambda function 
		t.start();
	}

}
