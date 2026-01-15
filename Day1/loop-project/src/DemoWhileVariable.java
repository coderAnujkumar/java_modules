
public class DemoWhileVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number=2;
        int j=2;
        boolean flag=true;
        while(j<number){
            if(number%j==0 && number!=2){
                flag=false;
                break;
            }
            j++;
        }

        if(flag==false){
            System.out.println("not prime");
        }
        else{
            System.out.println("prime");
        }
	}

}
