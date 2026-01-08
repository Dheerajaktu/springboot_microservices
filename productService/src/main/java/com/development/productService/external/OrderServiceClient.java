package com.development.productService.external;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Objects;

@Component
public class OrderServiceClient {
    @Autowired
    RestTemplate restTemplate;

    public Object getOrdersByProduct(Long productId){
        String BASE_URL = "http://localhost:8083/product/" + productId;
        System.out.println("===called order Service client ==>>" + BASE_URL);
        return restTemplate.getForObject(BASE_URL, Object.class);
    }
}
