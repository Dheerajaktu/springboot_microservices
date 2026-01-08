package com.development.userServiceMain.controller;


import com.development.userServiceMain.dto.UserDto;
import com.development.userServiceMain.dto.externalDtoResponse.UserOrderResponseDto;
import com.development.userServiceMain.dto.externalDtoResponse.UserOrderResponseDtoV1;
import com.development.userServiceMain.entity.UserEntity;
import com.development.userServiceMain.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController{

    @Autowired
    private UserService userService;

    // GET ALL USERS
    @GetMapping("/get-all")
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers()
                .stream()
                .map(this::toDto)
                .toList();
    }

    // CREATE USER
    @PostMapping("/create")
    public UserDto createNewUser(@RequestBody UserEntity user) {
        UserEntity saved = userService.createUser(user);
        return toDto(saved);
    }

    // UPDATE USER
    @PutMapping("/update/{id}")
    public UserDto updateUser(@PathVariable Long id, @RequestBody UserEntity user) {
        UserEntity updated = userService.updateUser(id, user);
        return toDto(updated);
    }

    // DELETE USER
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }

    // USER + ORDERS
    @GetMapping("/{userId}")
    public UserOrderResponseDto getOrdersByUserId(@PathVariable Long userId) {
        return userService.getUserWithOrders(userId);
    }

    // ENTITY → DTO MAPPER
    private UserDto toDto(UserEntity user) {
          return new UserDto(user.getId(), user.getName(), user.getEmail(), user.getPhone()
        );
    }

    @GetMapping("/v1/{userId}")
    public UserOrderResponseDtoV1 getUserByUserIdWithV1(@PathVariable Long userId) {
        return userService.getUserOrdersWithV1(userId);

    }

}


