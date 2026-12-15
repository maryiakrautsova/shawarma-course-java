package com.enums.orderCheck;

import static com.enums.orderCheck.OrderValidator.runCase;

public class Main {

    public static void main(String[] args) {

        var e = new OrderValidationException("size is required");

        e.getMessage();
        // → "OrderValidation: size is required"


        runCase(0,  RecipeSize.M, 2,  PaymentChoice.CARD);
        runCase(42, null,         2,  PaymentChoice.CARD);
        runCase(42, RecipeSize.L, 15, PaymentChoice.CARD);
        runCase(42, RecipeSize.L, 2,  null);
        runCase(42, RecipeSize.L, 5,  PaymentChoice.CASH);
        runCase(42, RecipeSize.L, 2,  PaymentChoice.CARD);
    }
}
