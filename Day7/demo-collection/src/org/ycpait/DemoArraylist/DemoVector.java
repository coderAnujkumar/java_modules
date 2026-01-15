package org.ycpait.DemoArraylist;

import java.util.Collections;
import java.util.List;
import java.util.Vector;
public class DemoVector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> arr;
		arr= new Vector<String>();
		arr.add("Anuj");
		arr.add("Aniket");
		arr.add("Shweta");
		arr.add("Ankur");
		arr.add("Arijit");
		System.out.println(arr);
		System.out.println("Size of array="+arr.size());
//		arr.add(10);
		System.out.println(arr);
		Collections.sort(arr);
		

	}

}
