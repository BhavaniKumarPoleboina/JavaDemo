package com.dsa;

public class SingleLL {
	
	
	Node head;
	public class Node{
		String data;
		Node nodeNext;
		Node(String data){
			this.data=data;
			this.nodeNext=null;
		}
		
		@Override
		public String toString() {
			return data;
		}
	}
	
	
	public void insertBefore(String data) {
		Node newNode=new Node(data);
		
		if(head==null) {
			head=newNode;
			return;
		}
		else {
			newNode.nodeNext=head;
			head=newNode;
		}
	}
	
	public void insertLast(String data) {
	    Node newNode=new Node(data);
	    if(head==null) {
	    	head=newNode;
	    	return;
	    }
	    Node currentNode=head;
	    
	    while(currentNode.nodeNext !=null) {
	    	currentNode=currentNode.nodeNext;
	    }
	    currentNode.nodeNext=newNode;
	    
	}
	
	void printList() {
		if(head==null) {
			System.out.println("no data is present");
			return;
		}
		
		Node currentnode=head;
		while(currentnode!=null) {
			System.out.print(currentnode + "-->");
			currentnode=currentnode.nodeNext;
		}
	}
	
	
	 void deleteFirst() {
		 if(head==null) {
			 System.out.println("list is empty");
			 return;
		 }
		 else {
			 head=head.nodeNext;
		 }
	 }
	 
	 void deleteLast() {
		 if(head==null) {
			 System.out.println("List is empty");
			 return;
		 }
		 else if(head.nodeNext==null) {
			 head=null;
		 }
		 else {
			 Node currentnode=head;
			 while(currentnode.nodeNext.nodeNext !=null) {
				 currentnode=currentnode.nodeNext;
			 }
			 
			 currentnode.nodeNext=null;
		 }
	 }
	 
	 
	 
	 
	 
	 
	public static void main(String[] args) {
		
		SingleLL sl=new SingleLL();
		
		
		System.out.println("Before Deletion:");
		sl.insertBefore("java");
		
		sl.insertBefore("React");
		
		sl.insertLast("Angular");
		
		sl.insertBefore("Spring Boot");
		
		sl.printList();
		
		System.out.println("\n After Deletion First:");
		
		sl.deleteFirst();
		
		sl.printList();
		
		System.out.println("\n After Deletion Last:");
		
		sl.deleteLast();
		
		sl.printList();
		
		
	}
}
