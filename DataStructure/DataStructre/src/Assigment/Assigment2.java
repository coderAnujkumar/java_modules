package Assigment;

import java.util.Scanner;

public class Assigment2 {

    static class TwoStacks {
        int arr[];
        int size;
        int top1, top2;

        // Constructor
        TwoStacks(int n) {
            size = n;
            arr = new int[n];
            top1 = -1;       // Stack1 starts from left
            top2 = n;        // Stack2 starts from right
        }

        // Push in Stack1
        void push1(int x) {
            // Check space between two stacks
            if (top1 < top2 - 1) {
                top1++;
                arr[top1] = x;
            }
        }

        // Push in Stack2
        void push2(int x) {
            if (top1 < top2 - 1) {
                top2--;
                arr[top2] = x;
            }
        }

        // Pop from Stack1
        int pop1() {
            if (top1 == -1) {
                return -1;
            }
            return arr[top1--];
        }

        // Pop from Stack2
        int pop2() {
            if (top2 == size) {
                return -1;
            }
            return arr[top2++];
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TwoStacks ts = new TwoStacks(100);  // array size 100

        while (sc.hasNext()) {
            String op = sc.next();

            switch (op) {

                case "push1":
                    ts.push1(sc.nextInt());
                    break;

                case "push2":
                    ts.push2(sc.nextInt());
                    break;

                case "pop1":
                    System.out.println(ts.pop1());
                    break;

                case "pop2":
                    System.out.println(ts.pop2());
                    break;

                default:
                    return;
            }
        }
    }
}
