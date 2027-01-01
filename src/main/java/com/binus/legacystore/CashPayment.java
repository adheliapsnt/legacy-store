package com.binus.legacystore;

public class CashPayment implements PaymentStratergy{
	private Logger logger;
	
	public CashPayment(Logger logger) {
		this.logger = logger;
	}

	@Override
	public boolean process(Customer customer, double amount) {
		logger.log("Processing CASH payment of Rp " + amount);
		return true;
	}

}
