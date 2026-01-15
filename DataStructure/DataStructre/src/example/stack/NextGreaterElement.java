package example.stack;

import java.util.Scanner;


public class NextGreaterElement {
	int[] nextGreaterElement(int arr[]) {
		
		return 0;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array:");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        // You will implement this function yourself
        int result[] = nextGreaterElement(arr);

        System.out.println("Next Greater Elements are:");
        for(int i = 0; i < n; i++){
            System.out.println(arr[i] + " → " + result[i]);
        }

	}

}
