package com.zarwone.customerservice.infrastructure.web.dto;

public record CustomerResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        AddressDTO address
) {
}
