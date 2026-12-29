package com.binus.legacystore;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OrderManager {

    public List<Order> orders = new ArrayList<>();
    public List<Customer> customers = new ArrayList<>();
    public List<Product> products = new ArrayList<>();

    private int nextOrderId = 1001;

    private EmailService emailService = new EmailService();
    private Logger logger = new Logger("[ORDER]");
    private PaymentProcessor paymentProcessor = new PaymentProcessor();

    //kebanyakkan parameter (long parameter list) -> Introduce Parameter Object
    //solusi:  ngelompokkin parameter yg berkaitan jadi satu objek
    public Order createOrder(int customerId,
                             Map<Integer, Integer> productQuantities,
                             String paymentType,
                             String shippingMethod,
                             String couponCode, GiftDetail giftDetail) {

    //kelompok: customer, payment, gift, discount, quantity
        Customer customer = findCustomer(customerId);

        if (customer == null) {
            logger.log("ERROR: Customer not found: " + customerId);
            return null;
        }
        if (!customer.isActive) {
            logger.log("ERROR: Customer is inactive");
            return null;
        }

        Order order = new Order();
        order.orderId = nextOrderId++;
        order.customerId = customerId;

        double subtotal = 0;
        double totalWeight = 0;

        for (Map.Entry<Integer, Integer> entry : productQuantities.entrySet()) {
            int productId = entry.getKey();
            int quantity = entry.getValue();

            Product product = findProduct(productId);

            if (product == null) {
                logger.log("Product not found: " + productId);
                continue;
            }

            if (!product.isAvailable) {
                logger.log("Product not available: " + product.name);
                continue;
            }
            if (product.stockQuantity < quantity) {
                logger.log("Insufficient stock for: " + product.name);
                continue;
            }

            OrderItem item = new OrderItem();
            item.productId = productId;
            item.productName = product.name;
            item.quantity = quantity;
            item.unitPrice = product.price;
            item.subtotal = product.price * quantity;
            order.items.add(item);

            subtotal += item.subtotal;
            totalWeight += product.weight * quantity;

            product.stockQuantity -= quantity;
        }

        if (order.items.isEmpty()) {
            logger.log("ERROR: No valid items in order");
            return null;
        }

        double discount = DiscountFactory.getDiscount(customer.customerType).calculate(subtotal);

        /*Sebelum dipindahkan, perhatikan ada 3 hal yang perlu dipertahankan:
1. Pengecekan couponCode != null dan tidak kosong.
2. Diskon DISKON10 dan DISKON20 dihitung dari subtotal.
3. NEWUSER hanya mendapat diskon jika tahun bergabung customer sama dengan tahun sekarang. 
Sementara FREESHIP tidak menambah diskon karena ongkir ditangani terpisah. */
        
        CouponStrategy coupon = CouponFactory.getCoupon(couponCode);

        double couponDiscount = 0;

        if (coupon != null) {
            couponDiscount = coupon.calculate(subtotal, customer.yearJoined, customer.customerType);
        }

        discount += couponDiscount;

        ShippingStrategy strategy = ShippingFactory.getStrategy(shippingMethod);

        double shipping = 0;

        if (strategy != null) {
            shipping = strategy.calculate(totalWeight);
        }   else  {
            logger.log("Unknown shipping method: " + shippingMethod);
        }

        if ("FREESHIP".equals(couponCode)) {
            shipping = 0;
        }

        double tax = (subtotal - discount) * 0.11;
        double total = subtotal - discount + shipping + tax;

        if (!paymentProcessor.isSupportedPaymentType(paymentType)) {
            logger.log("Unknown payment type: " + paymentType);
            restoreStock(order);
            return null;
        }

        boolean paymentSuccess = paymentProcessor.processPayment(
            paymentType, customer, total
        );

        if (!paymentSuccess) {
            restoreStock(order);
            logger.log("Payment failed for order");
            return null;
        }

        order.subtotal = subtotal;
        order.discount = discount;
        order.shipping = shipping;
        order.tax = tax;
        order.total = total;
        order.paymentType = paymentType;
        order.shippingMethod = shippingMethod;
        order.couponCode = couponCode;
        order.status = "PAID";
        order.isGift = giftDetail.isGift;
        order.giftMessage = giftDetail.giftMessage;

        customer.totalSpent += total;
        customer.addToOrderHistory(order.orderId);

        orders.add(order);

        emailService.sendOrderConfirmation(customer, order);

        logger.log("Order created: " + order.orderId + " for " + customer.name);
        return order;
    }

    private void restoreStock(Order order) {
        for (OrderItem item : order.items) {
            Product product = findProduct(item.productId);

            if (product != null) {
                product.stockQuantity += item.quantity;
            }
        }
    }

    public void addCustomer(Customer c) {
        customers.add(c);
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public Customer findCustomer(int customerId) {
        for (Customer c : customers) {
            if (c.id == customerId) return c;
        }
        return null;
    }

    public Product findProduct(int productId) {
        for (Product p : products) {
            if (p.productId == productId) return p;
        }
        return null;
    }

    public Order findOrder(int orderId) {
        for (Order o : orders) {
            if (o.orderId == orderId) return o;
        }
        return null;
    }

    public boolean cancelOrder(int orderId) {
        Order order = findOrder(orderId);
        if (order == null) {
            logger.log("Order not found: " + orderId);
            return false;
        }
        if (order.status.equals("SHIPPED") || order.status.equals("DELIVERED")) {
            logger.log("Cannot cancel order in status: " + order.status);
            return false;
        }

        for (OrderItem item : order.items) {
            Product p = findProduct(item.productId);
            if (p != null) {
                p.stockQuantity += item.quantity;
            }
        }

        Customer c = findCustomer(order.customerId);
        if (c != null) {
            c.totalSpent -= order.total;
        }

        order.status = "CANCELLED";
        logger.log("Order cancelled: " + orderId);
        return true;
    }

    public boolean shipOrder(int orderId, String trackingNumber) {
        Order order = findOrder(orderId);
        if (order == null) return false;
        if (!order.status.equals("PAID")) {
            logger.log("Order not in PAID status: " + orderId);
            return false;
        }
        order.status = "SHIPPED";
        order.trackingNumber = trackingNumber;
        order.shippedDate = new java.util.Date();
        Customer c = findCustomer(order.customerId);
        if (c != null) {
            emailService.sendShipmentNotification(c, order);
        }
        return true;
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public double getCustomerTotalSpent(int customerId) {
        Customer c = findCustomer(customerId);
        if (c == null) return 0;
        double total = 0;
        for (Order o : orders) {
            if (o.customerId == customerId && !o.status.equals("CANCELLED")) {
                total += o.total;
            }
        }
        return total;
    }
}
