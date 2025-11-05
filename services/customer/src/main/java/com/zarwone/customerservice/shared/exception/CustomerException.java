package com.zarwone.customerservice.shared.exception;

public abstract class CustomerException extends RuntimeException {
    CustomerException(String message) {
        super(message);
    }
}
