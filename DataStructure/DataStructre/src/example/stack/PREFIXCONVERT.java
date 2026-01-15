package example.stack;

import java.util.Scanner;
import java.util.Stack;


public class PREFIXCONVERT {
	int operation(int o1,int o2,int oper) {
		switch (oper) {
        
        case '*':
        	return o1*o2;
        case '/':
            return o1/o2;
        case '+':
        	return o1+o2;
        case '-':
            return o1-o2;
        default:
            return -1;
    }
	}
	int PrefixConvert(String exp) {
		Stack<Integer> st=new Stack<>();
		int n=exp.length();
		for(int i=n-1;i>=0;i--) {
			char ch = exp.charAt(i);
			
			if(ch=='+'||ch=='-'||ch=='*'||ch=='/') {
				int oprnd1=st.pop();
				int oprnd2=st.pop();
				int temp=operation(oprnd1,oprnd2,ch);
				st.push(temp);
				
			}
			else {
				
				int val = ch - '0';
                st.push(val);
			}
		}
		return st.pop();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
	    System.out.println("Enter an PREFIX expression:");
	    String infix = sc.nextLine();

	    PREFIXCONVERT obj = new PREFIXCONVERT();
	    int postfix = obj.PrefixConvert(infix);

	    System.out.println("Postfix Expression:");
	    System.out.println(postfix);
	}

}
