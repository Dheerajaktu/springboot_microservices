package com.development.userServiceMain.repository;

import com.development.userServiceMain.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<UserEntity, Long> {

}