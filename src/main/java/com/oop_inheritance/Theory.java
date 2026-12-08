package com.oop_inheritance;

import com.oop_basics.OrderResponse;

public class Theory {
    public static void main(String[] args) {

        LoginPage loginPage = new LoginPage("hhtp://google.com");
        OrdersPage ordersPage = new OrdersPage("hhtp://google.com");

        System.out.println(loginPage.readySelector());
        System.out.println(ordersPage.readySelector());

        loginPage.open();
        loginPage.waitLoaded();
        loginPage.enterCredentianls("test@test.com", "12345678");

        ordersPage.waitLoaded();

        Plane plane = new Plane();
        plane.startFly("Победа", 1000);
        plane.fly();
        plane.minDistance();
    }
}
