package com.binus.legacystore;

import java.util.Map;
import java.util.function.Function;

public class PaymentFactory {

	private static final Map<String, Function<Logger, PaymentStratergy>> STRATEGIES = Map.of(
			"CASH", logger -> new CashPayment(logger),
			"CREDIT_CARD", logger -> new CreditcardPayment(logger),
			"BANK_TRANSFER", logger -> new BankPayment(logger),
			"E_WALLET", logger -> new EwalletPayment(logger)
			);

	public static boolean isSupported(String paymentType) {
		return paymentType != null && STRATEGIES.containsKey(paymentType);
		}

	public static PaymentStratergy createStrategy(String paymentType, Logger logger) {
		if (!isSupported(paymentType)) {
			return null;
			}
		return STRATEGIES.get(paymentType).apply(logger);
		}
}
