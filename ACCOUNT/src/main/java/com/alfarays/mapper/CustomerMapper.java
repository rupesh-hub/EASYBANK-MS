package com.alfarays.mapper;

import com.alfarays.dto.CustomerDto;
import com.alfarays.entity.Customer;

public final class CustomerMapper {

    private CustomerMapper(){}

    public static CustomerDto toDto(Customer customer, CustomerDto dto) {
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setMobile(customer.getMobile());
        return dto;
    }

    public static Customer toEntity(CustomerDto dto, Customer customer) {
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setMobile(dto.getMobile());
        return customer;
    }

}
