package example.Student;

import java.util.LinkedList;
import java.util.Scanner;

public class Student_Management_System_Basic {

    // Static inner Snode class
    public static class Snode {
        int roll, age;
        String name, gender;

        Snode(int roll, String name, String gender, int age) {
            this.roll = roll;
            this.name = name;
            this.gender = gender;
            this.age = age;
        }

        void print_Snode() {
            System.out.println(
                "Roll No: " + roll +
                "\tName: " + name +
                "\tGender: " + gender +
                "\tAge: " + age
            );
        }
    }

    public static void main(String[] args) {

        LinkedList<Snode> StudentList = new LinkedList<>();
        Scanner in = new Scanner(System.in);

        // Adding records
        StudentList.add(new Snode(1, "abcde", "male", 26));
        StudentList.add(new Snode(2, "appu", "male", 16));
        StudentList.add(new Snode(3, "appi", "female", 6));
        StudentList.add(new Snode(4, "appa", "male", 56));

        // Print all
        System.out.println("\n===== STUDENT LIST =====");
        for (Snode item : StudentList) {
            item.print_Snode();
        }

        // Searching
        System.out.print("\nEnter roll number to search: ");
        int roll = in.nextInt();
        boolean found = false;

        for (Snode item : StudentList) {
            if (item.roll == roll) {
                System.out.println("\nFound:");
                item.print_Snode();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\n" + roll + " not found");
        }
    }
}
