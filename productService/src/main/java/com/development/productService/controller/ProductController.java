package com.development.productService.controller;

import com.development.productService.dto.ProductDtoResponse;
import com.development.productService.entity.ProductEntity;
import com.development.productService.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/get-all")
    public List<ProductEntity> all() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductDtoResponse get(@PathVariable Long id) {
        System.out.println("===called product service controller ===>>" + id);
        ProductEntity product = productService.getProduct(id);
        return new ProductDtoResponse(product.getId(), product.getName(), product.getPrice());
    }

    @PostMapping("/add-product")
    public ProductEntity create(@RequestBody ProductEntity product) {
        return productService.createProduct(product);
    }

    @PutMapping("/update/{id}")
    public ProductEntity update(@PathVariable Long id,
                                @RequestBody ProductEntity product) {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        return productService.deleteProduct(id);
    }
}
