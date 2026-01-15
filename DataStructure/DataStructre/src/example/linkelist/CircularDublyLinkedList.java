package example.linkelist;



public class CircularDublyLinkedList {

    Dnode root; // first node
    Dnode last; // last node

    // INSERT LEFT (Insert at beginning)
    void insert_left(int data) {
        Dnode n = new Dnode(data);

        if (root == null) {       // first node
            root = last = n;
            root.left = root.right = root;  // circular
        } else {
            n.right = root;
            n.left = last;

            root.left = n;
            last.right = n;

            root = n;  // new root
        }
    }


    // DELETE LEFT (delete first node)
    void delete_left() {
        if (root == null) {
            System.out.println("List empty");
        }
        else if (root == last) {   // only 1 node
            System.out.println(root.data + " Deleted");
            root = last = null;
        } 
        else {
            System.out.println(root.data + " Deleted");
            root = root.right;

            root.left = last;
            last.right = root;
        }
    }

    // INSERT RIGHT (Insert at end)
    void insert_right(int data) {
        Dnode n=new Dnode(data);
        if(root==null) {
        	root=last=n;
        	root.right=root;
        	root.left=root;
        }
        else {
        	n.left=last;
        	n.right=root;
        	root.left=n;
        	last.right=n;
        	last=n;
        }
    }

    // DELETE RIGHT (delete last node)
    void delete_right() {
        if (root == null) {
            System.out.println("List empty");
        }
        else if (root == last) { // only 1 node
            System.out.println(root.data + " Deleted");
            root = last = null;
        } 
        else {
            System.out.println(last.data + " Deleted");

            last = last.left;
            last.right = root;
            root.left = last;
        }
    }

    // PRINT LIST
    void print_list() {
        if (root == null) {
            System.out.println("List empty");
            return;
        }

        Dnode t = root;
        do {
            System.out.print("|" + t.data + "| <-> ");
            t = t.right;
        } while (t != root);

        System.out.println();
    }
    void print_reverse() {
        if (root == null) {
            System.out.println("List empty");
            return;
        }

        Dnode t = last;
        do {
            System.out.print("|" + t.data + "| <-> ");
            t = t.left;
        } while (t != last);

        System.out.println();
    }

    public static void main(String[] args) {
        CircularDublyLinkedList list = new CircularDublyLinkedList();

        list.insert_left(10);
        list.insert_left(20);
        list.insert_right(30);
        list.insert_right(40);

        list.print_list();

        list.delete_left();
        list.delete_right();
        list.print_list();
    }
}
