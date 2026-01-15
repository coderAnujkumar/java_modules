
public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String city=new String("Mumbai");
		System.out.println(city); // invoke toString() of String class.
		String s=new String();
		System.out.println(s);
//		System.out.println(city.length());
//		System.out.println(city.equals("Delhi"));
//		System.out.println(city.charAt(0));
//		System.out.println(city.substring(2));
//		System.out.println(city.substring(2,4));
//		System.out.println(city.contains("Mumbai"));
//		String newCity=city.replace('M', 'P');
//		System.out.println(city);
//        System.out.println(newCity);
        System.out.println("=======================");
        String s1=new String("a");
        String s2=new String("a");
        System.out.println(s1.equals(s2));
        System.out.println(s1==s2);;
        String s3="a";
        String s4="A";
        System.out.println("=======================");
        System.out.println(s3.equals(s4));
        System.out.println(s3==s4);
	}

}


