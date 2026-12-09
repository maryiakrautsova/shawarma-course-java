package com.oop_inheritance.shawarma_menu;

public class Shawarma extends MenuItem {

    private final boolean xl;

    Shawarma(String name, int basePrice, boolean xl) {
        super(name, basePrice);
        this.xl = xl;
    }


    @Override
    int price() {
        if (xl) {
            return basePrice + 100;
        }
        return basePrice;
    }

    @Override
    String kind() {
        return "Шаурма";
    }
}
