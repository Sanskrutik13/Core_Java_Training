package com.mmcoe.ds;

public class TestLinkedList {
   public static void main(String[] args) {
	LinkedList<Integer> list=new LinkedList<Integer>();
	list.add(20);
	list.add(30);
	list.add(40);
	
	list.insert(2, 25);
	list.insert(0, 5);
	list.insert(2, 15);
	list.insert(5, 28);
	
	list.remove(5);
	list.add(50);
	list.print();
	
	
}
}
