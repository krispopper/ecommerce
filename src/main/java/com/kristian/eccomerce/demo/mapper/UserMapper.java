package com.kristian.eccomerce.demo.mapper;

import com.kristian.eccomerce.demo.domain.entities.User;
import com.kristian.eccomerce.demo.dtos.CreateUserDto;
import com.kristian.eccomerce.demo.dtos.UserCreated;

public class UserMapper {
    public static User toUser(CreateUserDto createUserDto){
        User user = new User();
        user.setName(createUserDto.name());
        user.setLastName(createUserDto.lastName());
        user.setBirthDate(createUserDto.birthDate());
        return user;
    }

    public static UserCreated toUserDto(User user){
        return new UserCreated(user.getId(), user.getName(), user.getLastName(), user.getCreatedAt());
    }

}
