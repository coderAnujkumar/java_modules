package example.stack;

import java.util.Scanner;
import java.util.Stack;

public class ParenthesisCheck {
	static boolean Check_Wellness(String Pattern)
    {
        Stack<Character> obj = new Stack<>();
        for(char c:Pattern.toCharArray())//read char by char
        { if(c=='{')// if { push to stack
            obj.push(c);
        else if (c=='}')//if } pop if not empty else return false
        {
            if(obj.empty())//if empty false
                return false;
            else
                obj.pop();
        }
        }//for
        return (obj.empty());//end return stack.empty()
    }

	static boolean Check_Wellness_general(String pattern) {
		Stack<Character> st = new Stack<>();
		for(char c : pattern.toCharArray()) {		
			if(c == '(' || c == '{' || c == '[') {
				st.push(c);
			}
			else if(c == ')' || c == '}' || c == ']') { 
				if(st.isEmpty()) return false;  
				char top = st.pop();
				if(c == ')' && top != '(') return false;
				if(c == '}' && top != '{') return false;
				if(c == ']' && top != '[') return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Enter Pattern:");
		String pattern = in.next();
		boolean result = Check_Wellness(pattern);
		System.out.println("\nPattern:"+pattern+"is:"+result);
	}
}
