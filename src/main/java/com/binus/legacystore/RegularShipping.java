package com.binus.legacystore;

public class RegularShipping implements ShippingStrategy{

	@Override
	public double calculate(double totalWeight) {
		return Math.max(totalWeight * SystemConstants.REGULAR_SHIPPING_RATE, SystemConstants.REGULAR_MIN_SHIPPING);
	}
	
}