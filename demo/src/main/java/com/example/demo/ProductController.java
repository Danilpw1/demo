package com.example.demo;


import com.example.demo.dto.ProductRequestDto;
import com.example.demo.dto.ProductResponseDto;
import com.example.demo.entity.ProductEntity;
import com.example.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/products")
    public ProductResponseDto addProduct(@RequestBody ProductRequestDto productRequestDto) {
        return productService.addProduct(productRequestDto);
    }

    @GetMapping("/products")
    public List<ProductResponseDto> getProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/products/{id}")
    public ProductResponseDto getProduct(@PathVariable int id) {
        return productService.getProductById(id);
    }

    @DeleteMapping("/products/{id}")
    public boolean removeProducts(@PathVariable int id) {
        return productService.removeProductById(id);
    }

    @PutMapping("/product/{id}")
    public ProductResponseDto updateProduct(@PathVariable int id, @RequestBody ProductRequestDto productRequestDto) {
        return productService.updateProductById(id, productRequestDto);
    }
}
