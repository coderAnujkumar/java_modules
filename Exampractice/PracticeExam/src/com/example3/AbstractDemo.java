package com.example3;

import java.util.Scanner;

public class AbstractDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Circle input
        System.out.print("Enter radius of circle: ");
        double r = sc.nextDouble();

        Shape c = new Circle(r);   // abstract reference
        c.areas();
        c.Perimeter();

        System.out.println("-------------------");

        // Rectangle input
        System.out.print("Enter length of rectangle: ");
        int l = sc.nextInt();

        System.out.print("Enter breadth of rectangle: ");
        int  b = sc.nextInt();

        Shape rect = new Rectangle(l, b); // abstract reference
        rect.areas();
        rect.Perimeter();

        sc.close();
    }
}
