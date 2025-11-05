package com.zarwone.customerservice.shared.exception;

import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
public class CustomerNotFoundException extends CustomerException {
    public CustomerNotFoundException(String message) {
        super(message);
    }
}
