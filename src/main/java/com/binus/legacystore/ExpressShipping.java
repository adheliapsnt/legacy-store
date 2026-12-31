package com.binus.legacystore;

public class ExpressShipping implements ShippingStrategy{

	@Override
	public double calculate(double totalWeight) {
		return Math.max(totalWeight * SystemConstants.EXPRESS_SHIPPING_RATE, SystemConstants.EXPRESS_MIN_SHIPPING);
	}

}
