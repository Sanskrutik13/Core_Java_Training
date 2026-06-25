package demo;

public class ShoppingCart {
      private Product[] items;
      private double total;
      private int count;
 
 public ShoppingCart() {
	 items=new Product[5];
	 total=0;
	 count=0;	 	 
 }
 
 public void addToCart(Product p) {
	 if(count == items.length) {
		System.out.println("cart is full now!");
	 }
	 else {
		 items[count]=p;
		 total+=p.getPrice();
		 count++;
	 }
		 
 }
 public void checkout() {
	 for(int i=0; i<count;i++) {
		 System.out.println(items[i]);
		 System.out.println("cart total:" + total);
	 }
 }
 
}
