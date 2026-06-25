package com.mmcoe.cart;

public class TestShopping {
	public static void main(String[] args) {
		Product p1 = new Product("book", 300);
		Product p2 = new Product("shoes", 2000);
		Product p3 = new Product("watch", 7000);
		Product p4 = new Product("pen", 600);
		Product p5 = new Product("bottle", 500);
		Product p6 = new Product("shirt", 400);

		CartFactory factory = new CartFactory();
		Shopping cart = factory.newCart();

		try {
			cart.addToCart(p1);
			cart.addToCart(p2);
			cart.addToCart(p3);
			cart.addToCart(p4);
			cart.addToCart(p5);
			cart.addToCart(p6);
		} catch (ShoppingException e) {
			System.out.println(e.getMessage());
		}

		cart.checkout();
	}
}