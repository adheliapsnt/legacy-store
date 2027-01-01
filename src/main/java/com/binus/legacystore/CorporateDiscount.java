package com.binus.legacystore;

public class CorporateDiscount implements DiscountStrategy{

	@Override
	public double calculate(double subtotal) {
		return subtotal > SystemConstants.CORPORATE_THRESHOLD_HIGH ? subtotal * SystemConstants.CORPORATE_HIGH_RATE : subtotal * SystemConstants.CORPORATE_BASE_RATE;
	}
}
