package com.oop_inheritance.shawarma_menu;

public interface Discountable {

    int discountPercent();

    default int applyDiscount(int amount) {
        return amount - amount * discountPercent() / 100;
    }
}
