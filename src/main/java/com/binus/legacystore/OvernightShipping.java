package com.binus.legacystore;

public class OvernightShipping implements ShippingStrategy{

	@Override
	public double calculate(double totalWeight) {
		return Math.max(totalWeight * SystemConstants.OVERNIGHT_SHIPPING_RATE, SystemConstants.OVERNIGHT_MIN_SHIPPING);
	}

}
