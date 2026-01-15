package example.tree;

import java.util.Scanner;

public class Tree_Class {
    Node root;

    void insert(Node r, Node n) {
        if (root == null) {      // FIRST NODE
            root = n;
        } else {
            if (n.data < r.data) {
                if (r.left == null) {
                    r.left = n;
                } else {
                    insert(r.left, n);
                }

            } else {
                if (r.right == null) {
                    r.right = n;

                } else
                    insert(r.right, n);
            }
        }
    }

    void inorder(Node r) {
        if (r != null) {
            inorder(r.left);
            System.out.print(r.data + ",");
            inorder(r.right);
        }
    }

    void preorder(Node r) {
        if (r != null) {
            System.out.print(r.data + ",");
            preorder(r.left);
            preorder(r.right);
        }
    }

    void postorder(Node r) {
        if (r != null) {
            postorder(r.left);
            postorder(r.right);
            System.out.print(r.data + ",");
        }
    }
    int count_node(Node r) {
    	if(root==null) {
    		return 0;
    	}
    	else {
    		return 1+count_node(r.left)+count_node(r.right);
    	}
    }
    int sum_node(Node r) {
    	int sum=0;
    	if(root==null) {
    		return 0;
    	}
    	else {
    		
//    		int left=r.data+sum_node(r.left);
//    		int right=r.data+sum_node(r.right);
//    		return left+right;
    		return r.data+sum_node(r.left)+sum_node(r.right);
    	}
    }
    int count_node_leaf(Node r) {
        if (r == null) {
            return 0;
        }
        if (r.left == null && r.right == null) {
            return 1;
        }
        int left=count_node_leaf(r.left);
        int right=count_node_leaf(r.right);

        return  left+right;
    }

    int Depth_Total_node(Node r) {
    	int maxi=-1;
        if (r == null) {
            return 0;
        }
        int left=Depth_Total_node(r.left);
        int right=Depth_Total_node(r.right);
        return  1+Math.max(left, right);
    }

    public static void main(String arg[]) {
        Tree_Class obj = new Tree_Class();
        Scanner in = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.print("\nTree Menu");
            System.out.print("\n----------");
            System.out.print("\n1. insert");
            System.out.print("\n2. inorder");
            System.out.print("\n3. preorder");
            System.out.print("\n4. postorder");
            System.out.print("\n5. Count total Node");
            System.out.print("\n6. Count total leaf  Node");
            System.out.print("\n7. Depth_node  Node");
            
            System.out.print("\n0. Exit");
            System.out.print("\n: ");
            choice = in.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("\nEnter Data: ");
                    int data = in.nextInt();
                    Node n = new Node(data);
                    obj.insert(obj.root, n);

                    break;

                case 2:
                    obj.inorder(obj.root);
                    break;

                case 3:
                    obj.preorder(obj.root);
                    break;

                case 4:
                    obj.postorder(obj.root);
                    break;
                case 5:
                	System.out.println("Total Node="+obj.count_node(obj.root));
                    break;
                case 6:
                	System.out.println("Total Leaf Node ="+obj.count_node_leaf(obj.root));
                    break;
                case 7:
                	System.out.println("Total Depth ="+(obj.Depth_Total_node(obj.root)-1));
                    
                    break;

                case 0:
                    System.out.print("\nThanks for using the code. — Anuj");
                    break;

                default:
                    System.out.print("\nWrong Choice.");
                    break;

            }
        } while (choice != 0);
    }
}
