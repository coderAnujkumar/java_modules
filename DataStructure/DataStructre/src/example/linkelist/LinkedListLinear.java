package example.linkelist;

public class LinkedListLinear {
	Node root; //single data Member;
	//insert_left
	void insert_left(int data) {
		Node n=new Node(data);
		if(root==null) { // not assigned till now
			root=n;
		}
		else {
			n.next=root;
			root=n;
		}
	}
	void delete_left() {
	    if(root==null) {
	        System.out.println("List empty");
	    }
	    else {
	        Node temp=root;
	        temp=temp.next;
	        System.out.println(temp.data+"Deleted");
	    }
	}
	
	void insert_right(int data) {
		Node n=new Node(data);
		if(root==null) {
			root=n;
		}
		else {
			Node t=root;
			while(t.next!=null) {
				t=t.next;
			}
			t.next=n;
		}
	}
	void Delete_right() {
	    if (root == null) {
	        System.out.println("List is empty");
	    }
	    else if (root.next == null) {  
	        
	        System.out.println(root.data + " Deleted");
	        root = null;
	    }
	    else {
	        Node t = root;
	        Node current = t.next;

	        while (current.next != null) { 
	            t = current;
	            current = current.next;
	        }

	        System.out.println(current.data + " Deleted");
	        t.next = null;  
	    }
	}
	void Delete_right1() {
	    if (root == null) {
	        System.out.println("List is empty");
	    }
	    else if (root.next == null) {  
	        
	        System.out.println(root.data + " Deleted");
	        root = null;
	    }
	    else {
	        Node t = root;

	        while (t.next.next != null) { 
	            t=t.next;
	        }

	        System.out.println(t.data + " Deleted");
	        t.next = null;  
	    }
	}
	void print_list() {
		if(root==null) {
			System.out.println("List is empty");
		}
		else {
			Node t=root;
			while(t!=null) {
				System.out.println("|"+t.data+"|");
				t=t.next;
			}
			
		}
	}
	boolean searching_list(int key) {
		
		if(root==null) {
			System.out.println("List is empty");
		}
		else {
			Node t=root;
			while(t!=null) {
				if(t.data==key) {
					return true;
				}
				t=t.next;
			}
			
		}
		return false;
	}
	
	void insert_after(int ref,int new_element) {
		
		if(root==null) {
			System.out.println("List is empty");
		}
		else {
			Node t=root;
			while(t!=null) {
				if(t.data==ref) {
					System.out.println("Reference forund");
					Node n = new Node(new_element);
					n.next=t.next;
					t.next=n;
					return;
				}
				t=t.next;
			}
			
		}
		
	}
	void delete_inbetween(int element) {
		Node t=root;
		Node t2=root;
		while(t!=null) {
			if(t.data==element) {
				System.out.println("found");
				if(t==root) {
					root=root.next;
				}
				else if(t.next==null) {
					t2.next=null;
				}
				else {
					t2.next=t.next;
				}
				System.out.println(t.data+"delete");
				return;
			}
			t2=t;
			t=t.next;
		}
		if(t==null) {
			System.out.println("Element:"+ element+"not found");
		}
		
		
	}
	

}
