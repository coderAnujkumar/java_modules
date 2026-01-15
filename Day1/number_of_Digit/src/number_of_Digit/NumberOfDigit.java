package number_of_Digit;

public class NumberOfDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int count=0;
		int number=768;
		while(number>0) {
			
			number=number/10;
			count=count+1;
		}
		
		System.out.println("Number of digits: " + count);
    
	}
	

}
