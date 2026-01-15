package number_of_Digit;

public class ReverNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number=6078;
		int reverse=0;
		while(number>0) {
			int digit=number%10;
			reverse=reverse*10+digit;
			number=number/10;
			
		}
		System.out.println("reverse number is ="+ reverse);

	}

}
