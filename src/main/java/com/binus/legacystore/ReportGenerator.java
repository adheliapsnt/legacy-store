package com.binus.legacystore;

import java.util.List;

public class ReportGenerator {
	
    public String generateSalesReport(List<Order> orders, List<Customer> customers) {
    	return new SalesReport(orders).generate();
    }

    public String generateCustomerReport(List<Customer> customers, List<Order> orders) {
        return new CustomerReport(customers).generate();
    }

    public String generateInventoryReport(List<Product> products) {
        return new InventoryReport(products).generate();
    }
}
