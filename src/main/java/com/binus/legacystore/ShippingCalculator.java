package com.binus.legacystore;

import java.util.Map;

public class ShippingCalculator {
    private static final ShippingStrategy DEFAULT_SHIPPING =  new DefaultShipping();

    private static final Map<String, ShippingStrategy> STRATEGIES = Map.of(
    		"REGULAR", new RegularShipping(),
    		"EXPRESS", new ExpressShipping(),
            "OVERNIGHT", new OvernightShipping(),
            "PICKUP", new PickupShipping()
    		);

    public boolean isSupported(String shippingMethod) {
    	return shippingMethod != null && STRATEGIES.containsKey(shippingMethod);
    	}

    public ShippingStrategy getStrategy(String shippingMethod) {
        if (shippingMethod == null) {
            return DEFAULT_SHIPPING;
        }
        return STRATEGIES.getOrDefault(shippingMethod, DEFAULT_SHIPPING);
    }
    
    public double calculateShipping(String shippingMethod, double totalWeight) {
        return getStrategy(shippingMethod).calculate(totalWeight);
    }
    
    public double calculateShippingForOrder(Order order, java.util.List<Product> productCatalog) {
        double totalWeight = 0;
        for (OrderItem item : order.items) {
            for (Product p : productCatalog) {
                if (p.productId == item.productId) {
                    totalWeight += p.weight * item.quantity;
                    break;
                }
            }
        }
        return calculateShipping(order.shippingMethod, totalWeight);
    }
    
    public double calculateShippingDetailed(String method, double weight,
                                            String originCity, String destCity,
                                            String destCountry, boolean expedited,
                                            boolean insurance, double declaredValue) {
        double base = calculateShipping(method, weight);

        if (!"Indonesia".equalsIgnoreCase(destCountry)) {
            base = base * 3;
        }

        if (originCity != null && originCity.equalsIgnoreCase(destCity)) {
            base = base * 0.8;
        }

        if (expedited) {
            base = base * 1.5;
        }

        if (insurance) {
            base = base + (declaredValue * 0.01);
        }

        return base;
    }

    public int getEstimatedDeliveryDays(String method) {
        if (method.equals("REGULAR")) return 5;
        if (method.equals("EXPRESS")) return 2;
        if (method.equals("OVERNIGHT")) return 1;
        if (method.equals("PICKUP")) return 0;
        return 7;
    }
}
