package com.zarwone.customerservice.application;

import com.zarwone.customerservice.domain.model.Customer;

public interface CustomerService {
    Customer viewCustomerProfile(Long customerId);

    Long registerNewCustomer(Customer customer);

    void updateCustomerProfile(Long customerId, Customer customer);
}
