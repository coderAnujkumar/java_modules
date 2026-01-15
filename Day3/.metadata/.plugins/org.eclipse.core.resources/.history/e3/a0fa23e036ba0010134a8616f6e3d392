package employecreationsystem;
import java.util.Scanner;

public class EmployeeCreationSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Employees e1=new Employees("Anuj",10000);
//		e1.showDetails();
//		Employees e2=new Employees("Aniket",1000000);
//		e2.showDetails();
		Scanner sc=new Scanner(System.in);
		int choice=-1;
		Employees s=null;
		do{
			System.out.println("1.register new Employee");
			System.out.println("2.Display Details");
			System.out.println("-1 Exit");
			choice=sc.nextInt();
			switch(choice) {
			case 1:
				s=new Employees("Rushab",7860990);
				break;
			case 2:
				if(s!=null) {
					s.showDetails();
				}
				break;
			case -1:
				System.out.println("thank you so much");
				break;
			}
			
		}while(choice!=-1);
		
		
	}

}
