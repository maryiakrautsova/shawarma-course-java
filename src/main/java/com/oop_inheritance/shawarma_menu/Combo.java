package com.oop_inheritance.shawarma_menu;

public class Combo extends MenuItem implements Discountable {


    Combo(String name, int basePrice) {
        super(name, basePrice);
    }

    @Override
    int price() {
        return basePrice;
    }

    @Override
    String kind() {
        return "Комбо";
    }

    @Override
    public int discountPercent() {
        return 15;
    }

    @Override
    public int applyDiscount(int amount) {
        return Discountable.super.applyDiscount(amount);
    }
}
