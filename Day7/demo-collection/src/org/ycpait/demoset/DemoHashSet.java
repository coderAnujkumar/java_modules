package org.ycpait.demoset;

import java.util.HashSet;
import java.util.Set;

public class DemoHashSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<String> cities;
		cities = new HashSet<String>();
		cities.add("Mumbai");
		cities.add("pune");
		cities.add("Delhi");
		System.out.println(cities.size());
		System.out.println(cities.contains("Mumbai"));
//		System.out.println(cities.remove(cities));
		
	}

}
