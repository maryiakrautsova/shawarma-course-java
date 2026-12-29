package com.lambda_stream.order_list_analytics;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class OrderAnalytics {

    static List<OrderRow> paidByCustomer(List<OrderRow> orders, String customer) {
        return orders.stream()
                .filter(x -> x.getStatus() == OrderStatus.PAID)
                .filter(x -> Objects.equals(x.getCustomer(), customer))
                .toList();
    }

    static double revenue(List<OrderRow> orders) {

        return orders.stream()
                .filter(x -> x.getStatus() != OrderStatus.CANCELLED)
                .mapToDouble(OrderRow::getTotal)
                .sum();
    }

    static Map<OrderStatus, Long> countByStatus(
            List<OrderRow> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(OrderRow::getStatus, Collectors.counting()));
    }

    static Map<PaymentChoice, Double> revenueByPayment(
            List<OrderRow> orders) {
        return orders.stream()
                .filter(x -> x.getStatus() != OrderStatus.CANCELLED)
                .collect(Collectors.groupingBy(OrderRow::getPayment, Collectors.summingDouble(OrderRow::getTotal)));
    }

    static Page<OrderRow> page(List<OrderRow> orders, int pageNum, int pageSize) {
        List<OrderRow> items = orders.stream()
                .skip((long) (pageNum - 1) * pageSize)
                .limit(pageSize)
                .toList();

        return new Page<>(items, pageNum, pageSize,
                orders.size());
    }
}
