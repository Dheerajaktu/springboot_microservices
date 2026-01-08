package com.development.userServiceMain.service;

import com.development.userServiceMain.dto.externalDtoResponse.UserOrderResponseDto;
import com.development.userServiceMain.dto.externalDtoResponse.UserOrderResponseDtoV1;
import com.development.userServiceMain.entity.UserEntity;

import java.util.List;

public interface UserService {

    List<UserEntity> getAllUsers(); /* Returns all users from DB */

    UserEntity getUser(Long id);

    UserEntity createUser(UserEntity user);

    UserEntity updateUser(Long id, UserEntity user);

    String deleteUser(Long id);

    UserOrderResponseDto getUserWithOrders(Long userId);

    UserOrderResponseDtoV1 getUserOrdersWithV1(Long userId);
}
