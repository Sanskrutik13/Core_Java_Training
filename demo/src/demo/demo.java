package demo;

 public class demo {   
     private String name;
     private int age;
     
     public demo() {
    	 //calling another constructor on the same object, constructor chaning
//    	 name="Anonymous";
//    	 age=-1;
    	 this("Anonymous",-1);//constructor chaning
     }
     
     public demo(String name, int age) {
    	 this.name=name;
    	 this.age=age;
     }
     
     public void print() {
    	 System.out.println("Name:" + name +" Age:" + age);
     }
     
     @Override
	public boolean equals(Object obj) {
		if(obj instanceof demo) {
			demo d=(demo) obj;
			if(this.age==d.age && name.equals(d.name));
		}
		return false;
		
	}
     
     @Override
	 public String toString() {
		return "demo [name=" + name + ", age=" + age + "]";
	 }

	 public static void main(String[] args) {
		demo d1=new demo("sanskruti",20);
		d1.print();
		demo d2=new demo();
		d2.print();
		
		System.out.println(d1.hashCode());
		System.out.println(d2.hashCode());
		System.out.println(d1);// implicitly calls toString() on object
		
		 System.out.println(d1.equals(d2)); //equals() campares hascode
		 
//		 demo dc= (demo) d1.clone();//if we have to clone we have to write implement in class as a agrement!
		
		 
	}

	 
	 
	
     
}
