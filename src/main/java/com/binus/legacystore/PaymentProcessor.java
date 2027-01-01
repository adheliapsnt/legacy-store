package com.binus.legacystore;

public class PaymentProcessor {

    private Logger logger = new Logger("[PAY]");
    
    public boolean isSupportedPaymentType(String PaymentType) {
    	return PaymentFactory.isSupported(PaymentType);
    }

    public boolean processPayment(String paymentType, Customer customer, double amount) {
        PaymentStratergy strategy = PaymentFactory.createStrategy(paymentType, logger);
        if(logger == null) {
        	logger.log("Unknown payment type: " + paymentType);
        	return false;
        }
        return strategy.process(customer, amount);
    }

    public boolean refundPayment(String paymentType, Customer customer, double amount) {
        logger.log("Refund requested for " + paymentType + " of Rp " + amount);
        // TODO: implement actual refund logic
        return true;
    }

    public String lastTransactionId;

    public String getLastTransactionId() {
        return lastTransactionId;
    }
}
