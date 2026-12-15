package com.enums.orderCheck;

public class OrderValidationException extends RuntimeException {

  private static final String PREFIX = "OrderValidation: ";

  public OrderValidationException(String reason) {
      super(PREFIX + reason);
    }
}
