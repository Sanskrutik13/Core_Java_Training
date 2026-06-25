package com.mmcoe.cart;

public interface Shopping {
	void addToCart(Product p) throws ShoppingException;
	void checkout();
}