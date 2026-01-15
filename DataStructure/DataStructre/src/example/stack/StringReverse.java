package example.stack;

import java.util.Scanner;
import java.util.Stack;

public class StringReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Character> obj=new Stack<>();
		System.out.println("Enter word");
		
        Scanner in=new Scanner(System.in);
        String word=in.next();
		String reverse="";
		for(char c:word.toCharArray()) {
			obj.push(c);
		}
		
		for (int i = 0; i < word.length(); i++) {
		    reverse = reverse + obj.pop();
		}

		System.out.println(reverse);
        
        

	}

}
