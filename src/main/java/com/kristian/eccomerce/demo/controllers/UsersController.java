package com.kristian.eccomerce.demo.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kristian.eccomerce.demo.domain.services.UsersService;
import com.kristian.eccomerce.demo.dtos.CreateUserDto;
import com.kristian.eccomerce.demo.dtos.UserCreated;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("api/v1/users")
@Validated
@RequiredArgsConstructor
public class UsersController {
    private final UsersService usersService;
    @PostMapping
    public ResponseEntity<UserCreated> saveUser(@RequestBody CreateUserDto createUserDto) {
        UserCreated response = usersService.saveUser(createUserDto);
        return ResponseEntity.status(201).body(response);    
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserCreated> findById(@PathVariable @NotNull(message="El id no puede ser nulo") @Min(value=1, message="El id debe ser mayor a 1") Long id) {
        UserCreated user = usersService.findUserById(id);
        return ResponseEntity.ok().body(user);
    }
    
    

}
