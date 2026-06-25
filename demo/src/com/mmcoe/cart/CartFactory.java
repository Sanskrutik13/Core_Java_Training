package com.mmcoe.cart;

public final class CartFactory {
	 CartFactory() {
		
	}
	public Shopping newCart() {
		return new ShoppingCart();
	}
}