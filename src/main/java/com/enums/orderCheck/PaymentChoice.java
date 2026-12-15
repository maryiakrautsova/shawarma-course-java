package com.enums.orderCheck;

public enum PaymentChoice {

    CARD (true),
    CASH (false),
    SBP (true);

    private final boolean online;

    PaymentChoice(boolean online) {
        this.online = online;
    }

    boolean isOnline() {
        return online;
    }
}
