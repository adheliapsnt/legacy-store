package com.binus.legacystore;

import java.util.Map;

public class DiscountCalculator {
    private static final DiscountStrategy DEFAULT_STRATEGY = new NoDiscount();

    private static final Map<Integer, DiscountStrategy> CUSTOMER_STRATEGIES = Map.of(
        SystemConstants.CUSTOMER_REGULAR, DEFAULT_STRATEGY,
        SystemConstants.CUSTOMER_MEMBER, new MemberDiscount(),
        SystemConstants.CUSTOMER_VIP, new VIPDiscount(),
        SystemConstants.CUSTOMER_CORPORATE, new CorporateDiscount()
    );

    public static double calculateCustomerDiscount(Customer customer, double subtotal) {
        DiscountStrategy strategy = CUSTOMER_STRATEGIES.getOrDefault(
            customer.customerType, DEFAULT_STRATEGY
        );
        return strategy.calculate(subtotal);
    }

    public double calculateCouponDiscount(String couponCode, double subtotal, Customer customer) {
        if (couponCode == null || couponCode.isEmpty()) return 0;

        if (couponCode.equals("DISKON10")) {
            return subtotal * SystemConstants.COUPON_DISKON10;
        } else if (couponCode.equals("DISKON20")) {
            return subtotal * SystemConstants.COUPON_DISKON20;
        } else if (couponCode.equals("FREESHIP")) {
            return 0;
        } else if (couponCode.equals("NEWUSER")) {
            int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
            return customer.yearJoined == currentYear ? subtotal * SystemConstants.COUPON_NEWUSER : 0;
        } else if (couponCode.equals("VIPONLY")) {
        	return customer.customerType == 3 ? subtotal * SystemConstants.COUPON_VIPONLY : 0;
        } else if (couponCode.equals("CORPORATE5")) {
        	return customer.customerType == 4 ? subtotal * SystemConstants.COUPON_CORPORATES : 0;
        } else {
        	return 0;
        }
    }

    public double calculateTotalDiscount(Customer customer, double subtotal, String couponCode) {
        return calculateCustomerDiscount(customer, subtotal)
             + calculateCouponDiscount(couponCode, subtotal, customer);
    }

    public boolean isCouponValid(String couponCode) {
        if (couponCode == null) return false;
        return couponCode.equals("DISKON10") || couponCode.equals("DISKON20")
            || couponCode.equals("FREESHIP") || couponCode.equals("NEWUSER")
            || couponCode.equals("VIPONLY") || couponCode.equals("CORPORATE5");
    }
}
