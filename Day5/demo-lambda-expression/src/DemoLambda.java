
public class DemoLambda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int a=10;
//	Printable f=() -> {return 8;};
//	Printable f=() -> return 8;
	Printable f=() ->  8;
	
	
//  StringJoiner s=(String s1 ,String s2)->{return  s1+s2;};
//	StringJoiner s=( s1 ,s2)->{return  s1+s2;};
//	StringJoiner s=(String s1 ,String s2)->return  s1+s2;
	StringJoiner s=(s1 ,s2)->s1+s2;
	System.out.println(s.join("A","B"));
	
//  Taxable c=(double income )->{return income * 38.9;};
//	Taxable c=(income )->{return income * 38.9;};
//	Taxable c=income->{return income * 38.9;};
	Taxable c= income ->  income * 38.9;
	
	System.out.println(c.calculateTax(1000));
	
//	Searchable s=(String data)->{return true;};
//	Searchable S=( data)->{return true;};
//	Searchable S=data->{return true;};
	Searchable S=data -> true;
	
//	 FunctionalInterfaces F = (String s1) -> {return s1.length();};
	 
//	 FunctionalInterfaces F =  s1 -> {return s1.length();};
	 FunctionalInterfaces F =  s1 ->  s1.length();



	}

}
  