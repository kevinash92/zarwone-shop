package com.zarwone.customerservice.infrastructure.persistence.mapper;

import com.zarwone.customerservice.domain.model.Customer;
import com.zarwone.customerservice.infrastructure.persistence.entity.CustomerEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    Customer toCustomer(CustomerEntity customerEntity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFromCustomer(Customer customer, @MappingTarget CustomerEntity customerEntity);
}
