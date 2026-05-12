package com.kristian.eccomerce.demo.domain.services.impl;

import org.springframework.stereotype.Service;

import com.kristian.eccomerce.demo.domain.entities.User;
import com.kristian.eccomerce.demo.domain.services.UsersService;
import com.kristian.eccomerce.demo.dtos.CreateUserDto;
import com.kristian.eccomerce.demo.dtos.UserCreated;
import com.kristian.eccomerce.demo.exception.UserNotFoundException;
import com.kristian.eccomerce.demo.mapper.UserMapper;
import com.kristian.eccomerce.demo.repository.UsersRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UsersService{
    private final UsersRepository usersRepository;

    @Override
    @Transactional
    public UserCreated saveUser(CreateUserDto createUserDto){
        User user = UserMapper.toUser(createUserDto);
        usersRepository.save(user);
        return UserMapper.toUserDto(user);
    }

    @Override
    @Transactional
    public UserCreated findUserById(Long id){
        return UserMapper.toUserDto(usersRepository.findById(id).orElseThrow(UserNotFoundException::new ));
    }

}
