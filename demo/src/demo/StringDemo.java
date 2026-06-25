package demo;

public class StringDemo {
	public static void main(String[] args) {
		String s1="Hello";
		 String s2= new String("Hello");
		 String s3="Hello";
		 
		 System.out.println(s1==s2);
		 System.out.println(s1==s3);
		 
		 System.out.println(s1.equals(s2));
		 System.out.println(s1.equals(s3));
		 
		 s1=s1+" world";
		 System.out.println(s1);
		 
		 String cell="9321410105";
		 String cellRegex="[6-9][0-9]{9}";
		 
		 System.out.println(cell.matches(cellRegex));
		 
		 String email="sanskrutikarnuk13@gmail.com";
		 String emailRegex="^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
		 
		 System.out.println(email.matches(emailRegex));
	}
 
 
}
