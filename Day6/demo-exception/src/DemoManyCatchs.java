
public class DemoManyCatchs {

	public static void main(String[] args) {		
		try {
			String s=null;
			System.out.println(s.length());
			System.out.println(args[0]);
			System.out.println(1/0);
		}
		catch(ArithmeticException e) {
			System.out.println("cannot divid by zero");
			
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Array index outof bound");
		}
		catch(NullPointerException e) {
			System.out.println("can not invoek method on null refrence");
			
		}
		catch(Exception e) {
			System.out.println("genricType handle any type of exception");
		}
		System.out.println("After");
	}

}
