package com.development.orderService.service.Impl;

import com.development.orderService.dto.OrderDto;
import com.development.orderService.dto.OrderProductDtoResponse;
import com.development.orderService.dto.externalResponse.ProductDto;
import com.development.orderService.entity.OrderEntity;
import com.development.orderService.exception.customException.OrderNotFoundException;
import com.development.orderService.exception.customException.ProductCallFailedException;
import com.development.orderService.repository.OrderRepository;
import com.development.orderService.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;


/*
    OrderEntity createOrder(OrderEntity order);
    OrderEntity getAllOrder();
    OrderEntity getOrderById(Long id);
    OrderEntity updateOrderById(Long id, OrderEntity order);
    OrderResponse getOrderWithProduct(Long id);
    List<OrderEntity> getOrdersByUserId(Long userId);
    String deleteOrderById(Long id);
* */

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final String PRODUCT_SERVICE_URL = "http://localhost:8082/product/";
    private final RestTemplate restTemplate;


    @Autowired
    private OrderRepository orderRepository;


    @Override
    public OrderEntity createOrder(OrderEntity order) {
        return orderRepository.save(order);
    }

    @Override
    public List<OrderEntity> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public OrderEntity getOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order with id " + id + " not found"));
    }

//    @Override
//    public List<OrderEntity> getOrdersByUserId(Long userId) {
//        System.out.println("===Orders by UserId=IMP==>" + userId);
//        return orderRepository.findByUserId(userId);
//    }

    @Override
    public OrderEntity updateOrderById(Long id, OrderEntity order) {
        OrderEntity isOrderExist = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order with id " + id + " not found"));

        isOrderExist.setProductId(order.getProductId());
        isOrderExist.setQuantity(order.getQuantity());
        isOrderExist.setUserId(order.getUserId());
        return orderRepository.save(isOrderExist);
    }


    @Override
    public String deleteOrderById(Long id) {
        orderRepository.deleteById(id);
        return "Order with id " + id + " deleted";
    }


    /* MICROSERVICE END POINT */
    @Override
    public List<OrderProductDtoResponse> getOrderWithProduct(Long userId) {

        List<OrderEntity> orders = orderRepository.findByUserId(userId);
        if (orders.isEmpty()) throw new OrderNotFoundException(userId);
        List<OrderProductDtoResponse> responses = new ArrayList<>();


        for (OrderEntity orderTraverse : orders) {
            try {
                System.out.println("====Loop0====>>>"+ orderTraverse);
                ProductDto product = restTemplate.getForObject(PRODUCT_SERVICE_URL + orderTraverse.getProductId(), ProductDto.class);
                System.out.println("=LOOP=1=Product from API===LOOP===>>"+ product);
                if(product == null) continue;

                // Map OrderEntity -> OrderDto
                OrderDto orderDto = new OrderDto();

                orderDto.setOrderId(String.valueOf(orderTraverse.getOrderId()));
//               orderDto.set(orderTraverse.getQuantity());
                orderDto.setProductId(String.valueOf(product.getId()));
                orderDto.setProductName(product.getName());
                orderDto.setProductPrice(String.valueOf(product.getPrice()));

                OrderProductDtoResponse aggregateDto = new OrderProductDtoResponse();
                aggregateDto.setOrder(orderDto);
                aggregateDto.setProduct(product);
                responses.add(aggregateDto);
            } catch (HttpClientErrorException.NotFound ex) {
                // Product 404
                throw new ProductCallFailedException(
                        "Invalid productId " + orderTraverse.getProductId()
                );
            } catch (ResourceAccessException ex) {
                // Product service down
                throw new ProductCallFailedException(
                        "Product service is unavailable"
                );
            }
        }
        System.out.println("====FINAL RESPONSES=======>>"+ responses);
        return responses;
    }
}



// Map OrderEntity -> OrderDto
//OrderDto orderDto = new OrderDto();
//
//                orderDto.setOrderId();
//                orderDto.setProductName();
//                orderDto.setProductId();
//                orderDto.setProductPrice();
//OrderEntity(orderId=1, userId=1, productId=3, quantity=2)
// ORDER
//                private String orderId;
//                private String productId;
//                private String productName;
//                private String productPrice;


// PRODUCT
//                private Long id;
//                private String name;
//                private Double price;

//=       ===Loop0====>>>OrderEntity(orderId=1, userId=1, productId=3, quantity=2)
//        =LOOP=1=Product from API===LOOP===>>ProductDto(id=3, name=Laptop, price=55000.0)
//        ===Loop0====>>>OrderEntity(orderId=2, userId=1, productId=2, quantity=4)
//        =LOOP=1=Product from API===LOOP===>>ProductDto(id=2, name=iPhone 16, price=99999.0)
