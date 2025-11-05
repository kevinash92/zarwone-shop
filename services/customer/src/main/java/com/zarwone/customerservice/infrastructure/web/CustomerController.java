package com.zarwone.customerservice.infrastructure.web;

import com.zarwone.customerservice.application.CustomerService;
import com.zarwone.customerservice.infrastructure.web.dto.CustomerRequest;
import com.zarwone.customerservice.infrastructure.web.dto.CustomerResponse;
import com.zarwone.customerservice.infrastructure.web.mapper.CustomerDTOMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    private final CustomerDTOMapper mapper;

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable("customerId") Long customerId) {
        return ResponseEntity.ok(mapper.toResponse(customerService.viewCustomerProfile(customerId)));
    }

    @PostMapping
    public ResponseEntity<Long> createCustomer(@RequestBody @Valid CustomerRequest request) {
        Long customerId = customerService.registerNewCustomer(mapper.toCustomer(request));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{customerId}")
                .buildAndExpand(customerId)
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @PatchMapping("/{customerId}")
    public ResponseEntity<Void> updateCustomer(
            @PathVariable("customerId") Long customerId,
            @RequestBody CustomerRequest customerRequest) {
        customerService.updateCustomerProfile(customerId, mapper.toCustomer(customerRequest));
        return ResponseEntity.ok().build();
    }
}
