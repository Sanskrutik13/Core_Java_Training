package collection.api;

import java.util.HashMap;

public class MapDemo {
   public static void main(String[] args) {
	HashMap<String,String> map=new HashMap<>();
	
	map.put("scott", "tiger");
	map.put("jack", "jill");
	map.put("polo", "lili");
	map.put("jack", "rose");
	
	System.out.println("scott:"+map.get("scott"));
	System.out.println("Polo:"+map.get("polo"));
	System.out.println("jack:"+map.get("jack"));
	
	for(String key:map.keySet()) {
		System.out.println(key+":"+map.get(key));
	}
	
//	for(String e:map.values()) {
//		System.out.println(e);
//	}
	
	map.forEach((key,value)->System.out.println(key+":"+value));
	
	//print all keys and values without manually feeding keys
	
}
}
