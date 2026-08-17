package com.dsa;

import java.util.Scanner;

public class DoubleLL {
	
	
	private Node head;
	private Node tail;
	int size;
	
	
	
	DoubleLL(){
          this.head=head;
          this.tail=tail;
	}
	
	class Node{
		String data;
		Node prev,next;
		Node(String data){
			this.data=data;
			this.prev=null;
			this.next=null;
			size++;
		}
	}
	
	
	
	void insertFirst(String data) {
		Node newNode=new Node(data);
		
		if(head==null) {
			head=newNode;
			tail=newNode;
		}
		else {
			newNode.next=head;
			head.prev=newNode;
			head=newNode;
		}
	}
	
	
	
	void insertLast(String data) {
		Node node=new Node(data);
		if(tail==null) {
			head=node;
			tail=node;
		}
		else {
			node.prev=tail;
			tail.next=node;
			tail=node;
		}
	}
	
	
	void deleteFirst() {
		if(head==null) {
			System.out.println("list is empty");
			return;
		}
		else {
			
			head=head.next;
			head.next.prev=null;
			
		}
	}
   void deleteLast() {
	   
	   if(tail==null) {
		   System.out.println("List is empty");
	   }
	   else {
		   Node currentnode=head;
		   while(currentnode.next.next !=null) {
			   currentnode=currentnode.next;
		   }
	   }	   
	   
   }
   
   
   void insertAtSpecific(int pos,String data) {
	   
	   if(pos < 0 || pos > size) {
		   System.out.println("Not Valid Position");
		   
	   }
	   Node newNode=new Node(data);
	  if(pos == 0) {
		  if(head !=null) {
			  newNode.next=head;
			  head.prev=newNode;
		  }
		  head=newNode;
		  if(tail==null) {
			  tail=newNode;
		  }
		  
	  }
	  
	  else if(pos == size) {
		  tail.next=newNode;
		  newNode.prev=tail;
		  tail=newNode;
	  }
	  else {
		  Node current=head;
		  for(int i=0;i < pos-1;i++) {
			  current=current.next;
		  }
		  
		  newNode.next=current.next;
		  newNode.prev=current;
		  current.next.prev=newNode;
		  current.next=newNode;
	  }
	   
   }
   void printListWithForward() {
	   
	   if(head==null) {
		   System.out.println("list is empty");
		   return;
	   }
	   
	   else {
		   Node currentnode=head;
		   while(currentnode != null) {
			   System.out.print(currentnode.data + "-->");
			   currentnode=currentnode.next;
		   }
	   }
	   
   }
   
   
   
   void printListWithBackward() {
	   Node current=tail;
	   while(current !=null) {
		   System.out.print(current.data + "-->");
		   current=current.prev;
	   }
   }
   
   
   void deleteAtSpecific(int pos) {
	   if(pos < 0 || pos > size) {
		   System.out.println("Not Valid Position");
		   return;
	   }
	   if(head==null) {
		   System.out.println("List is empty");
		   return;
	   }
	   if(pos==0 && head != null) {
		   head=head.next;
		   head.prev=null;
	   }
	   
	   Node current=head;
	   for(int i=0;i<pos-1;i++) {
		   current=current.next;
	   }
	   
	   
	   if(current.next == null) {
		   current.prev.next=null;
	   }
	   else {
		   current.prev.next=current.next;
		   current.next.prev=current.prev;
	   }
	   size--;	   
   }
   
   
   
	public static void main(String[] args) {
		
		    Scanner sc = new Scanner(System.in);
	        DoubleLL s = new DoubleLL();  // ✅ Only one object, list persists

	        String choice = "y";  // default yes
	        while (choice.equalsIgnoreCase("y")) {
	            System.out.println("\n** Double Linked List **");
	            System.out.println(" 1. Add First \n 2. Add Last \n 3. printListWithForward \n 4. printListWithBackward \n 5. Delete First \n 6. Delete last "
	            		+ " \n 7. Exit \n 8. Insert at Specific \n 9. Delete At Specific");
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
	                    s.printListWithForward();
	                    break;
	                    
	                case 4:
	                	 s.printListWithBackward();
		                  break;
	                	
	                    
	                case 5:
	                    s.deleteFirst();
	                    break;
	                    
	                    
	                case 6:
	                    s.deleteLast();
	                    break;

	                case 7:
	                    System.out.println("Exiting...");
	                    System.exit(0);
	                    break;
	                    
	                case 8:
	                	System.out.println("Enter an position:");
	                	int pos=sc.nextInt();
	                    System.out.println("Enter an Data:");
	                    String data=sc.next();
	                    s.insertAtSpecific(pos, data);
	                    break;
	                case 9:
	                	System.out.println("Enter an position:");
	                	int p=sc.nextInt();
	                	s.deleteAtSpecific(p);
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
	

	
	



