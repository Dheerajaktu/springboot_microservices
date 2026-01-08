package com.development.orderService.service;

import com.development.orderService.dto.OrderProductDtoResponse;
import com.development.orderService.entity.OrderEntity;

import java.util.List;

public interface OrderService {
    OrderEntity createOrder(OrderEntity order);
    List<OrderEntity> getAllOrders();
    OrderEntity getOrderById(Long id);
    OrderEntity updateOrderById(Long id, OrderEntity order);
    List<OrderProductDtoResponse> getOrderWithProduct(Long id);
//    List<OrderEntity> getOrdersByUserId(Long userId);
    String deleteOrderById(Long id);
}


//  OrderEntity updateOrder(Long id, OrderEntity order);


