package com.enums.orderCheck;

public class OrderValidator {

    static void runCase(long recipeId, RecipeSize size,
                        int qty, PaymentChoice payment) {
        try {
            int price = OrderValidator.validateAndPrice(recipeId, size, qty, payment);
            System.out.println("[OK] price=" + price);
        } catch (OrderValidationException e) {
            System.out.println("[REJECT] " + e.getMessage());
        }
    }

    static int validateAndPrice(long recipeId, RecipeSize size,
                                int qty, PaymentChoice payment) {
        if (size == null) {
            throw new OrderValidationException("size is required");
        }

        int total = size.getBasePrice() * qty;

        if (recipeId <= 0) {
            throw new OrderValidationException("recipeId must be positive");
        }

        if (qty < 1 || qty > 10) {
            throw new OrderValidationException("qty must be between 1 and 10");
        }

        if (payment == null) {
            throw new OrderValidationException("payment is required");
        }
        if (total > 1000 && payment != PaymentChoice.CARD) {
            throw new OrderValidationException("cash not allowed for orders over 1000");
        }
        return total;
    }
}
