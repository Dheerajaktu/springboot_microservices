package com.development.orderService.repository;

import com.development.orderService.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
     List<OrderEntity> findByUserId(Long userId);
}
