package com.binus.legacystore;

public class DefaultShipping implements ShippingStrategy{

	@Override
	public double calculate(double totalWeight) {
		return totalWeight * SystemConstants.DEFAULT_SHIPPING_RATE;
	}

}
