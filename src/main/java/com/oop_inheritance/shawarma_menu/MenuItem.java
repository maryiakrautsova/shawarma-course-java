package com.oop_inheritance.shawarma_menu;

public abstract class MenuItem {

    protected final String name;
    protected final int basePrice;

    MenuItem(String name, int basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    abstract int price();
    abstract String kind();

    void printReceipt() {
        System.out.println("[" + kind() + "] " + name
                + " — " + price() + " руб");
    }
}
