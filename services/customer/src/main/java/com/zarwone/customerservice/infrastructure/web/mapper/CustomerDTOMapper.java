package com.zarwone.customerservice.infrastructure.web.mapper;

import com.zarwone.customerservice.domain.model.Customer;
import com.zarwone.customerservice.infrastructure.web.dto.CustomerRequest;
import com.zarwone.customerservice.infrastructure.web.dto.CustomerResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerDTOMapper {
    CustomerResponse toResponse(Customer customer);

    Customer toCustomer(CustomerRequest request);
}
