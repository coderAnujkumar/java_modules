package org.ycpait.DemoArraylist;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;


public class DemoArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		List cities;
//		cities = new ArrayList();
//		System.out.print(cities.size());
//		System.out.println();
//		cities.add("MUMBAI");
//		cities.add("pune");
//		System.out.println(cities);
//		System.out.println(cities.size());
//		cities.add("delhi");
//		System.out.println(cities);
//		System.out.println(cities.get(0));
////        System.out.println(cities.remove(1));  //remove element from given index (ArrayList);
//        System.out.println(cities);
//       cities.add(1,10);  // boxing primitive to wrapping because List can store only object type      
//        System.out.println(cities);
//        System.out.println("Befor"+cities);
//        Collections.sort(cities);
//        System.out.println("After"+ cities);
        
        List<String> cities;
		cities = new ArrayList<String>();
		System.out.print(cities.size());
		System.out.println();
		cities.add("MUMBAI");
		cities.add("pune");
		System.out.println(cities);
		System.out.println(cities.size());
		cities.add("delhi");
		System.out.println(cities);
		System.out.println(cities.get(0));
//        System.out.println(cities.remove(1));  //remove element from given index (ArrayList);
        System.out.println(cities);
//       cities.add(1,10);  // boxing primitive to wrapping because List can store only object type      
        System.out.println(cities);
        System.out.println("Befor"+cities);
        Collections.sort(cities);
        System.out.println("After"+ cities);
	}

}
