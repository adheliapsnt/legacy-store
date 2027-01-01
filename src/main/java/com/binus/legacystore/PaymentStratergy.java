package com.binus.legacystore;

public interface PaymentStratergy {
	boolean process(Customer customer, double amount);
}
