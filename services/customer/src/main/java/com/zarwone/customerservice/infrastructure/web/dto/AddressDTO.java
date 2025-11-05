package com.zarwone.customerservice.infrastructure.web.dto;

public record AddressDTO(
        String street,
        String zipcode,
        String houseNumber
) {
}
