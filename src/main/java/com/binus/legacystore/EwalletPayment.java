package com.binus.legacystore;

public class EwalletPayment implements PaymentStratergy{
	private Logger logger;
	
	public EwalletPayment(Logger logger) {
		this.logger = logger;
	}

	@Override
	public boolean process(Customer customer, double amount) {
		logger.log("Handling E_WALLET payment of Rp " + amount + " for " + customer.name);
		
		if(amount > SystemConstants.E_WALLET_LIMIT) {
			logger.log("Amount exceeds e-wallet limit");
			return false;
		}
		return true;
	}

}
