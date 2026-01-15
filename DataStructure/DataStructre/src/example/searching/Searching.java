package example.searching;

import java.util.Arrays;
import java.util.Scanner;

public class Searching {

    static int sequential_search(int a[], int key) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == key) {
                return i;
            }
        }
        return -1;
    }

    static int binary_search(int a[],int key,int start,int end) {
        while (start <= end) {
            int mid = (start+end)/2;
            if (a[mid]==key) {
                return mid;
            }
            else if (a[mid]>key) {
                end = mid-1;
            }
            else {
                start = mid+1;
            }
        }
        return -1;
    }
//    static void toString(int a[]) {    // Extra things 
//    	for(int i=0;i<a.length;i++) {
//    		System.out.print(a[i]);
//    	}
//    }
    public static void main(String[] args) {

        int[] a = {11, 9, 22, 5, 7, 33, 88, 33};
        Scanner sc = new Scanner(System.in);

        Arrays.sort(a); // sort for binary search
        System.out.println("Sorted Array: " + Arrays.toString(a));
        System.out.print("Enter key: ");
        int key = sc.nextInt();
        // int response=sequential_search(a,key); 
        // if(response==1) { 
        // System.out.println(key+" found at "+response+" in "+Arrays.toString(a)); 
        // 
        // } 
        // else{ 
        // System.out.println("element no found int this arra "+ Arrays.toString(a)); 
        // }
        int start = 0;
        int end = a.length - 1;
        int response = binary_search(a, key, start, end);
        if (response != -1) {
            System.out.println(key + " found at index " + response);
        } else {
            System.out.println("Element not found in array " + Arrays.toString(a));
        }
    }
}
