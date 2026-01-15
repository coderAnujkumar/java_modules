package example.linkelist;

import java.util.Scanner;

public class DoublyLinkedList {
    Dnode root;

    // Insert Left
    void insert_left(int data) {
        Dnode n = new Dnode(data);
        if (root == null) {
            root = n;
        } else {
            n.right = root;
            root.left = n;
            root = n;
        }
    }

    // Delete Left
    void delete_left() {
        if (root == null) {
            System.out.println("List empty");
            return;
        }

        Dnode temp = root;

        if (root.right == null) {  // Only 1 node
            root = null;
        } else {
            root = root.right;
            root.left = null;
        }
        System.out.println(temp.data + " Deleted");
    }

    // Insert Right
    void insert_right(int data) {
        Dnode n = new Dnode(data);
        if (root == null) {
            root = n;
        } else {
            Dnode t = root;
            while (t.right != null)
                t = t.right;

            t.right = n;
            n.left = t;
        }
    }

    // Delete Right
    void Delete_right() {
        if (root == null) {
            System.out.println("List is empty");
            return;
        }

        if (root.right == null) {
            System.out.println(root.data + " Deleted");
            root = null;
            return;
        }

        Dnode t = root;
        while (t.right != null)
            t = t.right;

        System.out.println(t.data + " Deleted");

        t.left.right = null;   // Remove last node
    }

    // Print Forward
    void print_list() {
        if (root == null) {
            System.out.println("List is empty");
            return;
        }

        Dnode t = root;
        while (t != null) {
            System.out.println("|" + t.data + "|");
            t = t.right;
        }
    }

    // Print Reverse
    void print_list_reverse() {
        if (root == null) {
            System.out.println("List is empty");
            return;
        }

        Dnode t = root;

        // Move to last node
        while (t.right != null)
            t = t.right;

        // Print backward
        while (t != null) {
            System.out.println("|" + t.data + "|");
            t = t.left;
        }
    }

    // Search
    boolean searching_list(int key) {
        Dnode t = root;
        while (t != null) {
            if (t.data == key)
                return true;
            t = t.right;
        }
        return false;
    }

    // Insert After
    void insert_after(int ref, int new_element) {
        if (root == null) {
            System.out.println("List is empty");
            return;
        }
        Dnode t = root;
        while (t != null) {
            if (t.data == ref) {
                Dnode n = new Dnode(new_element);
                n.right = t.right;
                n.left = t;
                if (t.right != null)
                    t.right.left = n;
                t.right = n;
                System.out.println("Inserted " + new_element + " after " + ref);
                return;
            }
            t = t.right;
        }
        System.out.println("Reference not found");
    }
    // Delete in-between
    void delete_inbetween(int element) {
        if (root == null) {
            System.out.println("List is empty");
            return;
        }
        Dnode t = root;
        while (t != null) {
            if (t.data == element) {
                if (t == root) {  // deleting first
                    delete_left();
                    return;
                }
                if (t.right == null) { // deleting last
                    Delete_right();
                    return;
                }
                // deleting middle
                t.left.right = t.right;
                t.right.left = t.left;
                System.out.println(element + " Deleted");
                return;
            }
            t = t.right;
        }
        System.out.println("Element not found");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoublyLinkedList list = new DoublyLinkedList();
        int ch;
        do {
            System.out.println("\n===== DOUBLY LINKED LIST OPS =====");
            System.out.println("1. Insert Left");
            System.out.println("2. Delete Left");
            System.out.println("3. Insert Right");
            System.out.println("4. Delete Right");
            System.out.println("5. Print List");
            System.out.println("6. Print List Reverse");
            System.out.println("7. Search Element");
            System.out.println("8. Insert After");
            System.out.println("9. Delete Element");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.print("Enter element: ");
                    list.insert_left(sc.nextInt());
                    break;
                case 2:
                    list.delete_left();
                    break;
                case 3:
                    System.out.print("Enter element: ");
                    list.insert_right(sc.nextInt());
                    break;
                case 4:
                    list.Delete_right();
                    break;
                case 5:
                    list.print_list();
                    break;
                case 6:
                    list.print_list_reverse();
                    break;
                case 7:
                    System.out.print("Enter key: ");
                    System.out.println(list.searching_list(sc.nextInt()) ? "\nFound" : "\nNot Found");
                    break;
                case 8:
                    System.out.print("Enter reference element: ");
                    int ref = sc.nextInt();
                    System.out.print("Enter new element: ");
                    int newel = sc.nextInt();
                    list.insert_after(ref, newel);
                    break;

                case 9:
                    System.out.print("Enter element to delete: ");
                    list.delete_inbetween(sc.nextInt());
                    break;

                case 0:
                    System.out.println("Exiting…");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (ch != 0);
    }
}
