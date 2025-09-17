package com.example.demo.service;

import com.example.demo.dto.ProductRequestDto;
import com.example.demo.dto.ProductResponseDto;
import com.example.demo.entity.ProductEntity;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.example.demo.mappers.ProductMapper.mapToEntity;
import static com.example.demo.mappers.ProductMapper.mapToResponseDto;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponseDto addProduct(ProductRequestDto productRequestDto) {
        ProductEntity newEntity = mapToEntity(productRequestDto);
        ProductEntity productEntity = productRepository.addProduct(newEntity);

        ProductResponseDto responseDto = mapToResponseDto(productEntity);
        return responseDto;
    }

    public List<ProductResponseDto> getAllProducts() {
        return productRepository.getAllProducts()
                .stream()
                .map(productEntity -> mapToResponseDto(productEntity))
                .toList();
    }

    public ProductResponseDto getProductById(int id) {
        Optional<ProductEntity> productOptional = productRepository.getProductById(id);

        if (productOptional.isEmpty()) {
            throw new IllegalArgumentException();
        }
        return mapToResponseDto(productOptional.get());
    }

    public boolean removeProductById(int id) {
        return productRepository.removeProductById(id);
    }

    public ProductResponseDto updateProductById(int id, ProductRequestDto productRequestDto) {
        ProductEntity newEntity = mapToEntity(productRequestDto);
        return mapToResponseDto(productRepository.updateProductById(id, newEntity));
    }
}
