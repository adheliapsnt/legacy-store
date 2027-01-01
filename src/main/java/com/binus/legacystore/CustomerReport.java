package com.binus.legacystore;

import java.util.List;

public class CustomerReport extends Report{
	private final List<Customer>customers;
	
	public CustomerReport (List<Customer>customers) {
		this.customers = customers;
	}

	@Override
	protected void appendDetails(StringBuilder sb) {
		for (Customer c : customers) {
            sb.append(c.id).append(" - ").append(c.name);
            sb.append(" (").append(c.getCustomerTypeLabel()).append(")");
            sb.append(" - Spent: Rp ").append(c.totalSpent);
            sb.append("\n");
        }
	}

	@Override
	protected String detailTitle() {
		return ("Customer List:\n");
	}

	@Override
	protected void appendSummary(StringBuilder sb) {
		int totalCustomers = customers.size();
        int activeCustomers = 0;
        int regularCount = 0;
        int memberCount = 0;
        int vipCount = 0;
        int corporateCount = 0;

        for (Customer c : customers) {
            if (c.isActive) activeCustomers++;
            if (c.customerType == 1) regularCount++;
            else if (c.customerType == 2) memberCount++;
            else if (c.customerType == 3) vipCount++;
            else if (c.customerType == 4) corporateCount++;
        }

        sb.append("Total Customers: ").append(totalCustomers).append("\n");
        sb.append("Active Customers: ").append(activeCustomers).append("\n");
        sb.append("  Regular: ").append(regularCount).append("\n");
        sb.append("  Member: ").append(memberCount).append("\n");
        sb.append("  VIP: ").append(vipCount).append("\n");
        sb.append("  Corporate: ").append(corporateCount).append("\n\n");
	}

	@Override
	protected String title() {
		return ("\n            CUSTOMER REPORT                         \n");
	}

}
