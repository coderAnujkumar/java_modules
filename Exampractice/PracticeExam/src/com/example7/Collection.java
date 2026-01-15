package com.example7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Collection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> list=new ArrayList<>();
		list.add("Anuj");
		list.add("Aniket");
		list.add("Shweta");
		list.add("junaid");
		list.add("aabhash");
		
//		System.out.println("student remove: "+ list.remove(0));
//		System.out.println("student Searching"+ list.indexOf("Anuj"));
//		System.out.println("student Searching"+ list.iterator());
		
		Iterator<String> ls=list.iterator();
		while(ls.hasNext()) {
			String name=ls.next();
			System.out.println(name);
		}
	}

}
