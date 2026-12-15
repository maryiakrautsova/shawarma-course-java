package com.enums.orderCheck;

public enum RecipeSize {

    S (149),
    M (199),
    L (269);

    private final int basePrice;

    RecipeSize(int basePrice) {
        this.basePrice = basePrice;
    }

    int getBasePrice() {
        return basePrice;
    }
}
