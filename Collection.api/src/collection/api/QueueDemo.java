package collection.api;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
public static void main(String[] args) {
	Queue<String> que=new LinkedList<>();
	
	que.offer("Apple");
	que.offer("Banana");
	que.offer("cherry");
	System.out.println(que.peek()); //fetch value but doesn't remove
	
	while(!que.isEmpty()) {
		System.out.println(que.poll()); //Fetch vlaue and remove from queue
	}
	
	System.out.println(que.poll());
	
	//implementation of DeQueue
	
	Deque<String> de=new LinkedList<>();
	
	de.add("Banana");
	de.add("Apple");
	de.add("watermelon");
	
	
	while(!de.isEmpty()) {
		System.out.println(de.pollLast());
	}
	
}
}
