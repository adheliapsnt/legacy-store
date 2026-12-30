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
            return subtotal * 0.10;
        } else if (couponCode.equals("DISKON20")) {
            return subtotal * 0.20;
        } else if (couponCode.equals("FREESHIP")) {
            return 0;
        } else if (couponCode.equals("NEWUSER")) {
            if (customer.yearJoined == java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)) {
                return subtotal * 0.15;
            }
            return 0;
        } else if (couponCode.equals("VIPONLY")) {
            if (customer.customerType == 3) {
                return subtotal * 0.25;
            }
            return 0;
        } else if (couponCode.equals("CORPORATE5")) {
            if (customer.customerType == 4) {
                return subtotal * 0.05;
            }
            return 0;
        }
        return 0;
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
