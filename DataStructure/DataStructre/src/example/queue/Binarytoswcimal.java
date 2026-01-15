package example.queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Binarytoswcimal {

    public static void main(String[] args) {

        Queue<Character> obj = new LinkedList<>();
        System.out.println("Enter number");

        Scanner in = new Scanner(System.in);
        String binary = in.next();

        for (char c : binary.toCharArray()) {
            obj.add(c);
        }

        int sum = 0;
        while (!obj.isEmpty()) {
            int num = obj.poll() - '0';  
            	sum += num * Math.pow(2, obj.size()); 
            
        }
        System.out.println("Decimal = " + sum);
    }
}
