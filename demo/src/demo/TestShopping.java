package demo;

public class TestShopping {
 
	public static void main(String[] args) {
		Product p1= new Product("book",300);
		Product p2=new Product("shoes",2000);
		Product p3=new Product("watch",7000);
		
		ShoppingCart sc=new ShoppingCart();
		sc.addToCart(p1);
		sc.addToCart(p2);
		sc.addToCart(p3);
		
		sc.checkout();
		
	}
}
