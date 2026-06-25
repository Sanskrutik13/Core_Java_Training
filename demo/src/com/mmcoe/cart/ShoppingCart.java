package com.mmcoe.cart;

import java.util.LinkedList;

public class ShoppingCart implements Shopping {
	private LinkedList<Product> items;
	private double total;
	private int count;

	public ShoppingCart() {
		items = new LinkedList<Product>();//use linked list instead of array
		total = 0;
		count = 0;
	}

	@Override
	public void addToCart(Product p) throws ShoppingException {
		if (items.size()==5) {
			throw new ShoppingException("cart is full now!");
		}
		items.add(p);
		total += p.getPrice();
		count++;
	}

	@Override
	public void checkout(){
		for(Product p:items) {
			System.out.println(p);
		}
		System.out.println(total);
	}
}