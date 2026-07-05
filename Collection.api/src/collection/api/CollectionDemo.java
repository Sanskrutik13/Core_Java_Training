package collection.api;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.TreeSet;

public class CollectionDemo {
	public static void main(String[] args) {
		 LinkedList<String> lst=new LinkedList<>();
		   lst.add("Microsoft");
		   lst.add("Google");
		   lst.addFirst("Apple");
		   lst.addLast("Apache");
		   lst.add(2,"Oracle");
		   
		   System.out.println("--- Travesing using for loop");
		   for(int i=0; i<lst.size();i++) {
			   System.out.println(lst.get(i));
			   
		   }
		   
		   
		   System.out.println("--- Travesing using Iterator");
		   Iterator<String> itr=lst.iterator();
		   while(itr.hasNext())
			   System.out.println(itr.next());
		   
		   System.out.println("--- Travesing using for-each");
		   for(String e:lst)
			   System.out.println(e);
		   
		   System.out.println("--- Travesing using for-each method");
		   lst.forEach(System.out::println);
		   
		   
		   ArrayList<String> ar=new ArrayList<>();
		   ar.add("Apple");
		   ar.add("IBM");
		   ar.add("JBoss");
		   
		   ar.addAll(lst);//merging a collection into another;
		   
		   System.out.println("--- Traversing over merged collection");
		   for(String e:ar) {
			   System.out.println(e);
		   }
		   
		   
		   HashSet<String> set=new HashSet<>(ar);
		   System.out.println("--- Trevesing over set collection");
		   for(String e:set) {
			   System.out.println(e);
		   }
		   
		   TreeSet<String> tree=new TreeSet<>(set);
		   System.out.println("--- Treversing over sorted collection");
		   for(String e:tree) {
			   System.out.println(e);
		   }
		   
		   
		   
	}
  
   
}
