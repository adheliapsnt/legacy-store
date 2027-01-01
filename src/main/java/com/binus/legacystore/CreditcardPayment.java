package com.binus.legacystore;

public class CreditcardPayment implements PaymentStratergy{
		private Logger logger;
		
		public CreditcardPayment(Logger logger) {
			this.logger = logger;
		}

		@Override
		public boolean process(Customer customer, double amount) {
			logger.log("Processing CREDIT_CARD payment for " + customer.name + " of Rp " + amount);
			
			if(amount > SystemConstants.CREDIT_CARD_LIMIT) {
				logger.log("Amount exceeds credit card limit");
				return false;
			}
			return true;
		}

	}
