package com.binus.legacystore;

import java.util.List;

public class SalesReport extends Report{
	private final List<Order>orders;
	

	public SalesReport (List<Order>orders) {
		this.orders = orders;
	}

	@Override
	protected void appendDetails(StringBuilder sb) {
		for (Order o : orders) {
            sb.append("Order #").append(o.orderId);
            sb.append(" - ").append(o.status);
            sb.append(" - Rp ").append(o.total);
            sb.append("\n");
        }
	}

	@Override
	protected String detailTitle() {
		return ("\nOrder Details:\n");
	}

	@Override
	protected void appendSummary(StringBuilder sb) {
		double totalSales = 0;
        double totalDiscount = 0;
        double totalTax = 0;
        double totalShipping = 0;
        int orderCount = 0;

        for (Order o : orders) {
            if (!o.status.equals("CANCELLED")) {
                totalSales += o.total;
                totalDiscount += o.discount;
                totalTax += o.tax;
                totalShipping += o.shipping;
                orderCount++;
            }
        }

        sb.append("Total Orders: ").append(orderCount).append("\n");
        sb.append("Total Sales: Rp ").append(totalSales).append("\n");
        sb.append("Total Discount: Rp ").append(totalDiscount).append("\n");
        sb.append("Total Tax: Rp ").append(totalTax).append("\n");
        sb.append("Total Shipping: Rp ").append(totalShipping).append("\n");
        sb.append("Average Order Value: Rp ");
        if (orderCount > 0) {
            sb.append(totalSales / orderCount);
        } else {
            sb.append("0");
        }
        sb.append("\n");
	}

	@Override
	protected String title() {
		return("\n              SALES REPORT                          \n");
	}

}
