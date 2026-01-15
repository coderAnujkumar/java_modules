import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;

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
//		
//		cities.forEach(str->System.out.println(str));
//		
//		List<String> citieswithm =new ArrayList<String>();
//		
//		for(String city: cities ) {
//			if(city.startsWith("M")) {
//				citieswithm.add(city);
//				
//			}
//		}
//		System.out.println(citieswithm);
//
//		List<Integer> lengthcites =new ArrayList<Integer>();
//		for(String city: cities ) {
//			
//			lengthcites.add(city.length());
//		}
//		System.out.println(lengthcites);
		
		//Day9
//		source type is list of String and result type is also list of string we use pridicates 
		Stream<String> streamCities=cities.stream();
		Stream<String> Filterstream=streamCities.filter(c->c.startsWith("M"));
		List<String> l1=Filterstream.toList();
		for(String city:l1) {
			System.out.println(city);
		}
		System.out.println("=========================");
		//If city length is 5 se jada hai to  
		Stream<String> Citieslength=cities.stream();
		Stream<String> Filterstreamlength=Citieslength.filter(l->l.length()>=5);
		List<String> l2=Filterstreamlength.toList();
		for(String city:l2) {
			System.out.println(city);
		}
		
//		source type is list of String and result type is also list of Integer we use Function. 
		Citieslength=cities.stream();
		Stream<Integer> Filterstreamlength1=Citieslength.map(s->s.length());
		List<Integer> lengt=Filterstreamlength1.toList();
		for(Integer city:lengt) {
			System.out.println(city);
		}
		
		
//		Shoerter way  This is the most apropriate way amy developer do code like this in prodution.
//		Same Question length.
		lengt=cities.stream()
				    .map(s->s.length())
				   .toList();
		// same question above in better way.
				l1=cities.stream()
		                   .filter(c->c.startsWith("M"))
		                   .toList();
		// same Question above length greater than 5 		
				l1=cities.stream()
						.filter(l->l.length()>=5)
						.toList();
		
		
		
	}


