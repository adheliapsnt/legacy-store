package com.binus.legacystore;

public class VIPDiscount implements DiscountStrategy{

	@Override
	public double calculate(double subtotal) {
		return subtotal > SystemConstants.VIP_THRESHOLD_HIGH ? subtotal * SystemConstants.VIP_HIGH_RATE : subtotal * SystemConstants.VIP_BASE_RATE;
	}

}
