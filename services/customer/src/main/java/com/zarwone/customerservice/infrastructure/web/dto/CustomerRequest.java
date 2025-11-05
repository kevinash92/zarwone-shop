package com.zarwone.customerservice.infrastructure.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record CustomerRequest(
        Long id,
        @NotNull(message = "Firstname is required")
        String firstName,
        String lastName,
        @NotNull(message = "Email is required")
        @Email(message = "Email address is not valid")
        String email,
        AddressDTO address
) {
}
