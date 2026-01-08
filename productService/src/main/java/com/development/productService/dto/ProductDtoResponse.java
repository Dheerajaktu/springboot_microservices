package com.development.productService.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDtoResponse {
//    private ProductEntity productEntity;
//    private Object orders;
    private Long id;
    private String name;
    private Double price;
}