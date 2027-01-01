package com.binus.legacystore;

import java.util.List;

public class InventoryReport extends Report{
private final List<Product>products;
	
	public InventoryReport (List<Product>products) {
		this.products = products;
	}

	@Override
	protected void appendDetails(StringBuilder sb) {
		for (Product p : products) {
            sb.append(p.productId).append(" - ").append(p.name);
            sb.append(" (").append(p.getCategoryLabel()).append(")");
            sb.append(" - Stock: ").append(p.stockQuantity);
            sb.append(" - Price: Rp ").append(p.price);
            sb.append("\n");
        }
	}

	@Override
	protected String detailTitle() {
		return ("Product List:\n");
	}

	@Override
	protected void appendSummary(StringBuilder sb) {
		int totalProducts = products.size();
        int outOfStockCount = 0;
        int lowStockCount = 0;
        double totalInventoryValue = 0;

        for (Product p : products) {
            if (p.stockQuantity == 0) outOfStockCount++;
            else if (p.stockQuantity < 10) lowStockCount++;
            totalInventoryValue += p.price * p.stockQuantity;
        }

        sb.append("Total Products: ").append(totalProducts).append("\n");
        sb.append("Out of Stock: ").append(outOfStockCount).append("\n");
        sb.append("Low Stock (<10): ").append(lowStockCount).append("\n");
        sb.append("Total Inventory Value: Rp ").append(totalInventoryValue).append("\n\n");
	}

	@Override
	protected String title() {
		return ("\n            INVENTORY REPORT                        \n");
	}

}
