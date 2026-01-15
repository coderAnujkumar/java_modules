package org.ycpait.demoset;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class DemoTreeSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<String> cities=new TreeSet<String>();
		cities.add("Mumbai");
		cities.add("Pune");
		cities.add("Delhi");
		System.out.println(cities);
		for(String city:cities) {  // visiting every element staring to end 
			System.out.print(city);
		}
		
		Iterator<String> i;
		i=cities.iterator();
		while(i.hasNext()) {
			String city=i.next();
			System.out.println(city);
			
			if(city.equals(city))
				i.remove();
			
			
		}
		System.out.println(cities);

	}

}
