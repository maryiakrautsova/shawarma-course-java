package com.oop_basics;

public class Theory {
    public static void main(String[] args) {
        OrderResponse orderResponse = new OrderResponse();
        System.out.println(orderResponse);
        System.out.println(orderResponse.getStatus());

        OrderResponse orderResponse2 = new OrderResponse(5, "DONE", 99.99, 10);
        System.out.println(orderResponse2.getId());

        orderResponse2.summary();

        orderResponse.addDiscount(200);
        System.out.println(orderResponse.getPrice());
        orderResponse.summary();
    }
}
