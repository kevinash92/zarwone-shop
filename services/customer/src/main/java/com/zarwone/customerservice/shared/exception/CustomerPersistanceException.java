package com.zarwone.customerservice.shared.exception;

public class CustomerPersistanceException extends CustomerException {
    public CustomerPersistanceException(String format) {
        super(format);
    }
}
