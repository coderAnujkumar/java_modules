package org.ycpait.wrapper;

public class DemoWrapper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=90;
		//primitive to wrapper
		//Integer iobj=new Integer(i);  //Depracated:- means old one This API is old one and not recomended to use may be removes from newer Version 
		Integer iobj=i;
		//Warper to primitive
		int j=iobj;
		
		
		//String to Wrapper
		Integer o =Integer.valueOf("77");
		//Wrapper to String 
		String str=o.toString();
		
		
		
		//String to Primitive
		int p=Integer.parseInt("87");
		//Primitive to String
		String data=Integer.toString(p);
		
		
		 
	}
	

}
