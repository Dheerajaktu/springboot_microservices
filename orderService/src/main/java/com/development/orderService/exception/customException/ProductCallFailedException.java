package com.development.orderService.exception.customException;

public class ProductCallFailedException extends RuntimeException {
    public ProductCallFailedException(String msg) {
        super(msg);
    }
}
