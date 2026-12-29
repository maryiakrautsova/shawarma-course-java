package com.lambda_stream.order_list_analytics;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<OrderRow> orders = List.of(
                new OrderRow(1, "Alice", OrderStatus.PAID, PaymentChoice.CARD, 320),
                new OrderRow(2,"Ben", OrderStatus.CREATED, PaymentChoice.CARD, 200),
                new OrderRow(3,"Melanie", OrderStatus.PAID, PaymentChoice.CASH, 550.78),
                new OrderRow(4,"Tom", OrderStatus.CANCELLED, PaymentChoice.CRYPTO, 1000),
                new OrderRow(5,"Alice", OrderStatus.PAID, PaymentChoice.CARD, 200),
                new OrderRow(6,"Fred", OrderStatus.COMPLETED, PaymentChoice.CASH, 300),
                new OrderRow(7,"Melanie", OrderStatus.CANCELLED, PaymentChoice.CASH, 280),
                new OrderRow(8,"Alice", OrderStatus.CANCELLED, PaymentChoice.CASH, 200),
                new OrderRow(9,"Gina", OrderStatus.PAID, PaymentChoice.CASH, 100)
        );

        OrderAnalytics.paidByCustomer(orders, "Melanie").forEach(System.out::println);
        System.out.println(OrderAnalytics.revenue(orders));
        System.out.println(OrderAnalytics.countByStatus(orders));
        System.out.println(OrderAnalytics.revenueByPayment(orders));
        System.out.println(OrderAnalytics.page(orders, 2, 4));
    }
}
