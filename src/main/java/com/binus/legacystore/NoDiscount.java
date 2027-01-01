package com.binus.legacystore;

public class NoDiscount implements DiscountStrategy{

	@Override
	public double calculate(double subtotal) {
		return 0;
	}

}
