package com.binus.legacystore;

public class MemberDiscount implements DiscountStrategy{

	@Override
	public double calculate(double subtotal) {
		return subtotal * SystemConstants.MEMBER_RATE;
	}

}
