package com.alfarays.service;

import com.alfarays.dto.CustomerDto;

public interface IAccountService {

    void create(CustomerDto dto);
    CustomerDto fetchAccount(String mobile);
    boolean update(CustomerDto customerDto);

    boolean delete(String mobile);

}
