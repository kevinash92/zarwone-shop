package com.zarwone.customerservice.infrastructure.persistence;

import com.zarwone.customerservice.infrastructure.persistence.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerSpringDataRepository extends JpaRepository<CustomerEntity, Long> {
    boolean existsByEmail(String email);
}
