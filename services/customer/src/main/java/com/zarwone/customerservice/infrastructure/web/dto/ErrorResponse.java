package com.zarwone.customerservice.infrastructure.web.dto;

import java.util.Map;

public record ErrorResponse(
        Map<String, String> errors
) {
}
