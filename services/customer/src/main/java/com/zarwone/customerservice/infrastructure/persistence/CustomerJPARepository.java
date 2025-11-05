package com.zarwone.customerservice.infrastructure.persistence;

import com.zarwone.customerservice.domain.model.Customer;
import com.zarwone.customerservice.domain.model.CustomerRepository;
import com.zarwone.customerservice.infrastructure.persistence.entity.CustomerEntity;
import com.zarwone.customerservice.infrastructure.persistence.mapper.CustomerMapper;
import com.zarwone.customerservice.shared.exception.CustomerNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CustomerJPARepository implements CustomerRepository {
    private final CustomerSpringDataRepository customerSpringDataRepository;

    private final CustomerMapper mapper;

    @Override
    public Optional<Customer> findById(Long id) {
        return customerSpringDataRepository.findById(id).map(mapper::toCustomer);
    }

    @Override
    public Long saveOrUpdate(Customer customer) {
        if (customer.getId() == null) {
            return saveCustomer(customer);
        }
        return updateCustomer(customer);
    }

    private Long saveCustomer(Customer customer) {
        CustomerEntity customerEntity = new CustomerEntity();
        mapper.updateFromCustomer(customer, customerEntity);
        customerSpringDataRepository.save(customerEntity);
        return customerEntity.getId();
    }

    private Long updateCustomer(Customer customer) {
        CustomerEntity customerEntity = customerSpringDataRepository.findById(customer.getId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

        mapper.updateFromCustomer(customer, customerEntity);
        return customerEntity.getId();
    }

    @Override
    public boolean existsById(Long id) {
        return customerSpringDataRepository.existsById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return customerSpringDataRepository.existsByEmail(email);
    }

}
