package com.development.orderService.exception.customException;



public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long userId) {
        super("No orders found for userId " + userId);
    }
}
