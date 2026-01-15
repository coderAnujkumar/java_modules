import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DemoProcessing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> cities;
		cities = new ArrayList();
		cities.add("Mumbai");
		cities.add("Delhi");
		cities.add("Pune");
		cities.add("Mysure");
		cities.add("Manglore");
		
		cities.forEach(str->System.out.println(str));
		
		List<String> citieswithm =new ArrayList<String>();
		
		for(String city: cities ) {
			if(city.startsWith("M")) {
				citieswithm.add(city);
				
			}
		}
		System.out.println(citieswithm);

		List<Integer> lengthcites =new ArrayList<Integer>();
		for(String city: cities ) {
			
			lengthcites.add(city.length());
		}
		System.out.println(lengthcites);
		

	}

}
