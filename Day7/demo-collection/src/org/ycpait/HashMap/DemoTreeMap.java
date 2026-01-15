package org.ycpait.HashMap;

import java.util.Map;
import java.util.TreeMap;

public class DemoTreeMap {

	public static void main(String[] args) {
		
				// TODO Auto-generated method stub
				Map<Integer,String> cities ;
				cities=new TreeMap<Integer,String>();
				cities.put(22,"mumbai");
				cities.put(33, "bangolre");
				cities.put(11, "Delhi");
				
				System.out.println(cities);
				System.out.println(cities.size());
				System.out.println(cities.get(22));
				System.out.println(cities.containsKey(11));
				System.out.println(cities.containsValue("mumbai"));
				// duplicate value not allowed
				cities.put(11, "goa");
				System.out.println(cities);
				cities.put(20, "mumbai");
				System.out.println(cities);
				cities.remove(11);
//				cities.clear();
				
				System.out.println(cities);
			

	}

}
