package Assigment;

import java.util.Scanner;

public class SmartInventoryTracker {

    void bubble_sort(int[] arr) {
        int n = arr.length;
        int temp;

        for (int i =0;i<n-1; i++) {
            for (int j=0; j<n-i-1;j++) {
                if (arr[j]>arr[j + 1]) {
                    temp=arr[j];
                    arr[j]=arr[j + 1];
                    arr[j+1] = temp;
                }}}
    }

    int binary_searching(int[] arr, int key) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;

            if (arr[mid] == key)
                return mid;
            else if (arr[mid] > key)
                end = mid - 1;
            else
                start = mid + 1;
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SmartInventoryTracker obj = new SmartInventoryTracker();
        System.out.println("Enter number of phones:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter phone prices:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Before sorting:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        obj.bubble_sort(arr);
        System.out.println("\nAfter sorting:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        int result = obj.binary_searching(arr, 1000);

        if (result != -1)
            System.out.println("\nPhone found at index " + result);
        else
            System.out.println("\nPhone not found");
    }
}
