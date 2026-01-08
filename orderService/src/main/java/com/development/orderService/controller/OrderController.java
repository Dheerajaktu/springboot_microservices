package com.development.orderService.controller;

import com.development.orderService.dto.OrderProductDtoResponse;
import com.development.orderService.entity.OrderEntity;
import com.development.orderService.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private final OrderService orderService;


//    @GetMapping("/user/{id}")
//    public List<OrderEntity> getOrdersByUserId(@PathVariable Long id) {
//        System.out.println("===Orders by UserId===>" + id);
//        return orderService.getOrdersByUserId(id);
//    }


    @GetMapping("/all")
    public List<OrderEntity> getAllOrders() {
        return orderService.getAllOrders();
    }

//    @GetMapping("/{id}")
//    public OrderEntity getOrder(@PathVariable Long id) {
//        System.out.println("===get product by id Called===>");
//        return orderService.getOrderById(id);
//    }


    @PostMapping("/create")
    public OrderEntity create(@RequestBody OrderEntity order) {
        System.out.println("===CREATE BODY===>>>"+ order);
        return orderService.createOrder(order);
    }

    @PutMapping("/update/{id}")
    public OrderEntity update(@PathVariable Long id, @RequestBody OrderEntity order) {
        return orderService.updateOrderById(id, order);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        orderService.deleteOrderById(id);
        return "Order deleted successfully";
    }


    /* MICROSERVICE SERVICE END POINT */
    @GetMapping("/{userId}")
    public List<OrderProductDtoResponse> getOrderWithProduct(@PathVariable Long userId) {
        System.out.println("===get product by id Called===>"+ userId);
        return orderService.getOrderWithProduct(userId);
    }

//    public List<OrderProductDtoResponse> getOrdersByUserId(
//            @PathVariable Long userId) {
//        return orderService.getOrdersByUserId(userId);
//    }

}
