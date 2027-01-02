package com.binus.legacystore;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

class LegacyCharacterizationTest {

    private Order createBaselineOrder() {
        Order order = new Order();
        order.orderId = 101;
        order.customerId = 1;
        order.orderDate = new Date();
        order.items = new ArrayList<>();
        order.subtotal = 100000.0;
        order.discount = 0.0;
        order.shipping = 15000.0;
        order.tax = 11000.0;
        order.total = 126000.0;
        order.paymentType = "E_WALLET";
        order.shippingMethod = "REG";
        order.status = "PAID";
        order.isGift = false;
        return order;
    }

    private Customer createBaselineCustomer() {
        Customer customer = new Customer();
        customer.id = 1;
        customer.isActive = true;
        customer.name = "Budi Santoso";
        customer.email = "budi@example.com";
        customer.phoneNumber = "08123456789";
        customer.street = "Jl. Kebon Jeruk No. 10";
        customer.city = "Jakarta Barat";
        customer.postalCode = "11530";
        customer.country = "Indonesia";
        customer.customerType = 2; // MEMBER
        return customer;
    }

    private Product createBaselineProduct() {
        Product product = new Product();
        product.productId = 1;
        product.name = "Item Baseline";
        product.price = 100000.0;
        product.weight = 1.0;
        product.stockQuantity = 10;
        product.isAvailable = true;
        return product;
    }

    @Test
    void characterizeOrderManagerCreateOrder_baseline() {
        OrderManager orderManager = new OrderManager();
        orderManager.addCustomer(createBaselineCustomer());
        orderManager.addProduct(createBaselineProduct());

        Map<Integer, Integer> items = new HashMap<>();
        items.put(1, 1);

        Order created = assertDoesNotThrow(() -> orderManager.createOrder(
                1,
                items,
                "E_WALLET",
                "REGULAR",
                null,
                false,
                "NONE"
        ));

        assertNotNull(created);
        assertEquals("PAID", created.status);
    }

    @Test
    void characterizeOrderManagerTaxCalculation_baseline() {
        OrderManager orderManager = new OrderManager();
        orderManager.addCustomer(createBaselineCustomer()); // MEMBER -> diskon 5%
        orderManager.addProduct(createBaselineProduct());   // harga 100000, berat 1.0

        Map<Integer, Integer> items = new HashMap<>();
        items.put(1, 2); // subtotal 200000, diskon 10000, shipping 15000

        Order created = orderManager.createOrder(
                1,
                items,
                "CASH",
                "REGULAR",
                null,
                false,
                "NONE"
        );

        assertNotNull(created);
        assertEquals(200000.0, created.subtotal, 0.01);
        assertEquals(10000.0, created.discount, 0.01);
        assertEquals(15000.0, created.shipping, 0.01);
        assertEquals((200000.0 - 10000.0) * 0.11, created.tax, 0.01);
        assertEquals(
                200000.0 - 10000.0 + 15000.0 + ((200000.0 - 10000.0) * 0.11),
                created.total,
                0.01
        );
    }

    @Test
    void characterizeStockRestoration_baseline() {
        OrderManager orderManager = new OrderManager();
        orderManager.addCustomer(createBaselineCustomer());
        Product product = createBaselineProduct();
        orderManager.addProduct(product);

        // 1. Gagal bayar E_WALLET (> 20.000.000) -> stok harus kembali utuh
        Product mahal = new Product();
        mahal.productId = 2;
        mahal.name = "Item Mahal";
        mahal.price = 25000000.0;
        mahal.weight = 1.0;
        mahal.stockQuantity = 5;
        mahal.isAvailable = true;
        orderManager.addProduct(mahal);

        Map<Integer, Integer> gagalItems = new HashMap<>();
        gagalItems.put(2, 1);
        Order failedOrder = orderManager.createOrder(
                1,
                gagalItems,
                "E_WALLET",
                "PICKUP",
                null,
                false,
                "NONE"
        );
        assertNull(failedOrder);
        assertEquals(5, mahal.stockQuantity);

        // 2. Cancel order yang sudah PAID -> stok harus kembali ke semula
        Map<Integer, Integer> suksesItems = new HashMap<>();
        suksesItems.put(1, 3);
        Order paidOrder = orderManager.createOrder(
                1,
                suksesItems,
                "CASH",
                "PICKUP",
                null,
                false,
                "NONE"
        );
        assertNotNull(paidOrder);
        assertEquals(7, product.stockQuantity);

        assertTrue(orderManager.cancelOrder(paidOrder.orderId));
        assertEquals(10, product.stockQuantity);
    }

    @Test
    void characterizeInvoiceGenerateInvoice_baseline() {
        Invoice invoice = new Invoice();
        Order order = createBaselineOrder();
        Customer customer = createBaselineCustomer();

        String output = invoice.generateInvoice(order, customer);

        assertNotNull(output);
        assertTrue(output.contains("INV-" + order.orderId));
        assertTrue(output.contains(">>> MEMBER <<<"));
        assertTrue(output.contains(customer.name));
    }

    @Test
    void characterizePaymentProcessorProcessPayment_baseline() {
        PaymentProcessor processor = new PaymentProcessor();
        Customer customer = createBaselineCustomer();

        assertTrue(processor.processPayment("CASH", customer, 50000.0));
        assertTrue(processor.processPayment("CREDIT_CARD", customer, 5000000.0));
        assertFalse(processor.processPayment("CREDIT_CARD", customer, 150000000.0));
        assertTrue(processor.processPayment("BANK_TRANSFER", customer, 100000.0));
        assertTrue(processor.processPayment("E_WALLET", customer, 500000.0));
        assertFalse(processor.processPayment("E_WALLET", customer, 25000000.0));
        assertFalse(processor.processPayment("CRYPTO", customer, 50000.0));
    }
}