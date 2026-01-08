package com.development.orderService.dto;

import com.development.orderService.dto.externalResponse.ProductDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderProductDtoResponse {
   private ProductDto product;
//   private OrderEntity order;
    private OrderDto order;
}

