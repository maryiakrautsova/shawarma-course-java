package com.methods;

import java.util.*;

public class ShawarmaHelpers {

    // 1. menuLine
    // 2. orderTotal
    // 3. availableDishes
    // 4. countOrders
    // 5. joinDishes
    // 6. isOnMenu

    public static void main(String[] args) {
        var menu = List.of("Шаурма", "Фалафель", "Кола");
        var orders = List.of("Шаурма", "Кола", "Шаурма");
        var sold = Set.of("Фалафель");
        var prices = List.of(250, 90, 250);

        System.out.println(menuLine("Шаурма", 250));
        System.out.println(orderTotal(prices));
        System.out.println(availableDishes(menu, sold));
        System.out.println(countOrders(orders));
        System.out.println(joinDishes(menu));
        System.out.println(isOnMenu(menu, "кола"));
        }

    // → "Шаурма классическая — 250 руб"
    public static String menuLine(String dish, int price) {
        return dish + " — " + price + " руб";
    }

    // 590
    public static int orderTotal(List<Integer> prices) {
        int sum = 0;
        for (int n : prices) {
            sum += n;
        }
        return sum;
    }

    // [Шаурма, Кола]
    public static List<String> availableDishes(List<String> menu, Set<String> soldOut) {
        List<String> result = new ArrayList<>(menu);
        result.removeAll(soldOut);
        return result;
    }


    // {Шаурма=2, Кола=1}
    static Map<String, Integer> countOrders(List<String> orders) {
        Map<String, Integer> countedItems = new HashMap<>();
        for (String item : orders) {
            if (countedItems.containsKey(item)) {
                int oldCount = countedItems.get(item);
                countedItems.put(item, oldCount + 1);
            } else {
                countedItems.put(item, 1);
            }
        }
        return countedItems;
    }

    // Шаурма, Фалафель, Кола
    public static String joinDishes(List<String> dishes) {
        if (dishes.isEmpty()) {
            return "пусто";
        }
        return dishes.toString();
    }

    // true
    public static boolean isOnMenu(List<String> menu, String dish) {
        for (String item : menu) {
            if (item != null && item.equalsIgnoreCase(dish)) {
                return true;
            }
        }
        return false;
    }
}


