package example.stack;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class Infix_Expression_Postfix {
	
	int precedence(char ch) {
	    switch (ch) {
	        case '^':
	            return 3;
	        case '*':
	        	return 2;
	        case '/':
	            return 2;
	        case '+':
	        	return 1;
	        case '-':
	            return 1;
	        default:
	            return -1;
	    }
	}
	String infixToPostfix(String exp) {	
	    Stack<Character> obj = new Stack<>();
	    ArrayList<String> list = new ArrayList<>();

	    for (char c : exp.toCharArray()) {
	        if (c == '(') {
	            obj.push(c);
	        }
	        else if (c == ')') {
	            while (!obj.empty() && obj.peek() != '(') {
	                char temp = obj.pop();
	                list.add(String.valueOf(temp));
	            }
	            obj.pop(); 
	        }
	        else if (c == '+' || c == '-' || c == '/' || c == '*' || c == '^') {

	            while (!obj.empty() && precedence(obj.peek()) > precedence(c)) {
	                char temp = obj.pop();
	                list.add(String.valueOf(temp));
	            }
	            obj.push(c);
	        }
	        else {
	            list.add(String.valueOf(c));
	        }
	    }
	    while (!obj.empty()) {
	        char temp = obj.pop();
	        if (temp != '(' && temp != ')')
	            list.add(String.valueOf(temp));
	    }
	    StringBuilder sb = new StringBuilder();
	    for (String s : list) {
	        sb.append(s);
	    }
	    return sb.toString();
	}
	public static void main(String[] args) {

	    Scanner sc = new Scanner(System.in);
	    System.out.println("Enter an infix expression:");
	    String infix = sc.nextLine();

	    Infix_Expression_Postfix obj = new Infix_Expression_Postfix();
	    String postfix = obj.infixToPostfix(infix);

	    System.out.println("Postfix Expression:");
	    System.out.println(postfix);
	}

}
