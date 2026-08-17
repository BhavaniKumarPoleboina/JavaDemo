package com.dsa;

import java.util.Scanner;

public class Tree {
	
	
	public static Scanner sc=new Scanner(System.in);
	
	
	
	public static Node createNode() {
		
		Node root=null;
		System.out.println("Enter the data");
		int data=sc.nextInt();
		if(data == -1) {
			return null;
		}
		root = new Node(data);
		System.out.println("Enter the  left for " + data);
		root.left=createNode();
		System.out.println("Enter the right for " + data);
		root.right=createNode();
		return root;
		
	}
	
	
	
	public static void main(String[] args) {
		Node root=createNode();
		System.out.println(root);

	}

}

class Node{
	int data;
	Node left;
	Node right;
	Node(int data){
		this.data=data;
	}
}

