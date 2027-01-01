package com.binus.legacystore;

public class SystemConstants {

    public static final int CUSTOMER_REGULAR = 1;
    public static final int CUSTOMER_MEMBER = 2;
    public static final int CUSTOMER_VIP = 3;
    public static final int CUSTOMER_CORPORATE = 4;

    public static final int CATEGORY_ELECTRONICS = 1;
    public static final int CATEGORY_BOOKS = 2;
    public static final int CATEGORY_CLOTHING = 3;
    public static final int CATEGORY_FOOD = 4;
    public static final int CATEGORY_OTHER = 5;

    public static final double TAX_RATE = 0.11;
    
    public static final double MEMBER_RATE = 0.05;
    public static final double VIP_THRESHOLD_HIGH = 1_000_000;
    public static final double VIP_BASE_RATE = 0.10;
    public static final double VIP_HIGH_RATE = 0.15;
    public static final double CORPORATE_THRESHOLD_HIGH = 5_000_000;
    public static final double CORPORATE_BASE_RATE = 0.08;
    public static final double CORPORATE_HIGH_RATE = 0.12;
    
    public static final double REGULAR_SHIPPING_RATE = 5_000;
    public static final double REGULAR_MIN_SHIPPING = 15_000;
    public static final double EXPRESS_SHIPPING_RATE = 10_000;
    public static final double EXPRESS_MIN_SHIPPING = 25_000;
    public static final double OVERNIGHT_SHIPPING_RATE = 20_000;
    public static final double OVERNIGHT_MIN_SHIPPING = 50_000;
    public static final double DEFAULT_SHIPPING_RATE = 5_000;
    
    public static final double COUPON_DISKON10 = 0.10;
    public static final double COUPON_DISKON20 = 0.20;
    public static final double COUPON_NEWUSER = 0.15;
    public static final double COUPON_VIPONLY = 0.25;
    public static final double COUPON_CORPORATES = 0.05;
    
    public static final double CREDIT_CARD_LIMIT = 100_000_000;
    public static final double E_WALLET_LIMIT = 20_000_000;

    public static final int MAX_CART_ITEMS = 100;
    public static final int MAX_RETRY_ATTEMPTS = 3;
    public static final String DEFAULT_TIMEZONE = "Asia/Jakarta";
    public static final boolean ENABLE_AUDIT_LOG = true;
    public static final int CACHE_TTL_SECONDS = 3600;

    public static final boolean FEATURE_LOYALTY_ENABLED = false;
    public static final boolean FEATURE_GIFT_WRAP = false;
    public static final boolean FEATURE_MULTI_CURRENCY = false;
}
