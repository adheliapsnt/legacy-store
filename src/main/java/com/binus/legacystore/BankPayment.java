package com.binus.legacystore;

public class BankPayment implements PaymentStratergy {
	private Logger logger;
	
	public BankPayment(Logger logger) {
		this.logger = logger;
	}

	@Override
	public boolean process(Customer customer, double amount) {
		logger.log("Processing BANK_TRANSFER for " + customer.name);
		return true;
	}

}
