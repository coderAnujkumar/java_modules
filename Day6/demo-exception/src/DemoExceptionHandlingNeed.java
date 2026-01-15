
public class DemoExceptionHandlingNeed {

	public static void main(String[] args) {
		// TODO Auto-generated method stub'
		int num1=2;
		int num2=0;
		try {
		int result=num1/num2;
		System.out.println("Result is = " + result);
		}
		catch(ArithmeticException e){
			System.out.println(" can not divide by zero");
			e.printStackTrace(); 
		}
	}

}
