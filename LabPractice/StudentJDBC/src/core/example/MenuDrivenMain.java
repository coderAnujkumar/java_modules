package core.example;

import java.util.Scanner;

public class MenuDrivenMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int ch;
		
		do {
			System.out.println("\n1 Insert");
            System.out.println("2 Display");
            System.out.println("3 Update");
            System.out.println("4 Delete");
            System.out.println("5 Exit");
            System.out.println("Enter task ");
            ch = sc.nextInt();
            switch(ch) {
            case 1:
            	StudentCRUD.insert("Aniket", 22, "C++");
            	StudentCRUD.insert("Shweta", 22, "Spring");
            	break;
            case 2:
            	StudentCRUD.SelectAll();
            	break;
            case 3:
            	StudentCRUD.update(1,"Anuj kumar");
            	break;
            case 4:
            	StudentCRUD.Delete(3);
            	break;
            case 5:
            	break;
            default:
            	System.out.println("user choise wrong number");
            }
		}while(ch!=0);
		 sc.close();
	}

}
