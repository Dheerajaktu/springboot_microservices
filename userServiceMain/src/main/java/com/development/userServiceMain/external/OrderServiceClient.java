package com.development.userServiceMain.external;


import com.development.userServiceMain.dto.externalDtoResponse.OrderProductExternalDto;
import com.development.userServiceMain.dto.externalDtoResponse.UserOrderResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class OrderServiceClient {
    private static final String ORDER_SERVICE_URL = "http://localhost:8083/order/";

    @Autowired
    private RestTemplate restTemplate;
    public List<OrderProductExternalDto> getOrdersByUserId(Long userId) {
        return restTemplate.exchange(
                ORDER_SERVICE_URL + userId,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<OrderProductExternalDto>>() {}
        ).getBody();
    }
}

//    public UserOrderResponseDto getOrdersByUserId(Long userId) {
//        return restTemplate.exchange(API_URL + userId, HttpMethod.GET, null, new ParameterizedTypeReference<List<UserOrderResponseDto>>() {}).getBody();
//    }

