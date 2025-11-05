package com.zarwone.customerservice.application;

import com.zarwone.customerservice.domain.model.Customer;
import com.zarwone.customerservice.domain.model.CustomerRepository;
import com.zarwone.customerservice.shared.exception.CustomerNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public Customer viewCustomerProfile(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException(String.format("No customer found with the provided ID: %s", customerId)));
    }

    @Override
    @Transactional
    public Long registerNewCustomer(Customer customer) {
        customer.setId(null);
        return customerRepository.saveOrUpdate(customer);
    }

    @Override
    @Transactional
    public void updateCustomerProfile(Long customerId, Customer customer) {
        customer.setId(customerId);
        customerRepository.saveOrUpdate(customer);
    }
}
