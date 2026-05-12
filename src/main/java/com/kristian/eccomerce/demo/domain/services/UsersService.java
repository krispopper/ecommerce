package com.kristian.eccomerce.demo.domain.services;

import com.kristian.eccomerce.demo.dtos.CreateUserDto;
import com.kristian.eccomerce.demo.dtos.UserCreated;

public interface UsersService {
    UserCreated saveUser(CreateUserDto dto);
    UserCreated findUserById(Long id);
}