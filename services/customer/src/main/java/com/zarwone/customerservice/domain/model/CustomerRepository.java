package com.zarwone.customerservice.domain.model;

import java.util.Optional;

public interface CustomerRepository {
    Optional<Customer> findById(Long id);

    Long saveOrUpdate(Customer customer);

    boolean existsById(Long id);

    boolean existsByEmail(String email);
}
