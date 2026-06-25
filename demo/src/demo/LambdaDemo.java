package demo;
//the functionalinterface in single interface and lambda are design for functionalinterface
//lambda works with function interface
//Types of functional Interface
//-supplier:SAM return value but dose not take arguments
//-consumer:SAM takes dosen't return anything
//-biconsumer:take two values returns nothings
//-predicate:takes value retrurn boolean 
//-Bipredicate:taken 2 values and return boolean
//-Function:takes value nd returns value 
//-Bifunction:takes 2 value and return valaue

@FunctionalInterface
interface Hello{
	String greet();
	
	default void Demo() { //default method
		System.out.println("Hello demo"+temp());
	}
	
	static void Test() { //static method
		System.out.println("Hello test");
	}
	
	private String temp() { //private method
		return "Hello Temp";
	}
}

@FunctionalInterface
interface Printer{
	void print(String name);
}
public class LambdaDemo {
  public static void main(String[] args) {
	Hello h1=()->"Hello Lambda";
	System.out.println(h1.greet());
	h1.Demo();
	Hello.Test();
	
	
	Hello h2=()->{
		String msg="Bonjour Lambda";
		return msg;
	};
	
	System.out.println(h2.greet());
	
	Printer p1=(name)->System.out.println(name);
	p1.print("sanskruti");
	
	Printer p2=System.out::println;// :: this operater is known as method reference
	p2.print("Amazing");
}
}
