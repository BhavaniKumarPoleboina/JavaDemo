package com.dsa;

import java.util.Scanner;

public class SingleLL1 {

    Node head;

    public class Node {
        String data;
        Node next;

        public Node(String data) {
            this.data = data;
            this.next = null;
        }

        @Override
        public String toString() {
            return data;
        }
    }

    // Insert at beginning
    public void insertFirst(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    // Insert at end
    public void insertLast(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node currentNode = head;
        while (currentNode.next != null) {
            currentNode = currentNode.next;
        }
        currentNode.next = newNode;
    }

    // Print the list
    void printList() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node currentNode = head;
        while (currentNode != null) {
            System.out.print(currentNode + " ---> ");
            currentNode = currentNode.next;
        }
        System.out.println("null");
    }
    
    void deleteFirst() {
    	if(head==null) {
    		System.out.println("List is empty");
    		return;
    	}
    	else {
    		head=head.next;
    	}
    	System.out.println("Deleted Successfully");
    }
    
    public void deleteLast() {
    	if(head==null) {
    		System.out.println("List is empty");
    		return;
    	}
    	else {
    		Node currentnode=head;
    		while(currentnode.next.next !=null) {
    			currentnode=currentnode.next;
    		}
    		currentnode.next=null;
    	}
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SingleLL1 s = new SingleLL1();  // ✅ Only one object, list persists

        String choice = "y";  // default yes
        while (choice.equalsIgnoreCase("y")) {
            System.out.println("\n** Single Linked List **");
            System.out.println(" 1. Add First \n 2. Add Last \n 3. Display \n 4. Delete First \n 5. Delete last  \n 6. Exit");
            System.out.print("Enter Your Choice: ");
            int n = sc.nextInt();

            switch (n) {
                case 1:
                    System.out.print("Enter data to insert at first: ");
                    String dataFirst = sc.next();
                    s.insertFirst(dataFirst);
                    break;

                case 2:
                    System.out.print("Enter data to insert at last: ");
                    String dataLast = sc.next();
                    s.insertLast(dataLast);
                    break;

                case 3:
                    s.printList();
                    break;
                    
                case 4:
                    s.deleteFirst();
                    break;
                    
                    
                case 5:
                    s.deleteLast();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

            // Ask user if they want to continue
            System.out.print("\nDo you want to continue? (y/n): ");
            choice = sc.next();
        }

        System.out.println("Program ended. Goodbye!");
    }
}
