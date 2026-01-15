package example.stack;

import java.util.Scanner;
import java.util.Stack;

public class DecimaltoBinary {

    public static void main(String[] args) {
        Stack<Integer> obj = new Stack<>();
        System.out.println("Enter number");

        Scanner in = new Scanner(System.in);
        int num = in.nextInt();

        // Push remainders to stack
        while (num > 0) {
            obj.push(num % 2);
            num = num / 2;
        }

        // Pop from stack to form binary string
        String binary = "";
        while (!obj.isEmpty()) {
            binary += obj.pop();
        }

        System.out.println("Binary: " + binary);
    }
}
