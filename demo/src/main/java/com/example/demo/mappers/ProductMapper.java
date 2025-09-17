package com.example.demo.mappers;

import com.example.demo.dto.ProductRequestDto;
import com.example.demo.dto.ProductResponseDto;
import com.example.demo.entity.ProductEntity;

public class ProductMapper {

    public static ProductResponseDto mapToResponseDto(ProductEntity productEntity) {
        ProductResponseDto responseDto = new ProductResponseDto();
        responseDto.setId(productEntity.getId());
        responseDto.setInfo(productEntity.getName() + " : " + productEntity.getPrice() + " руб ");
        return responseDto;
    }

    public static ProductEntity mapToEntity(ProductRequestDto productRequestDto) {
        ProductEntity newEntity = new ProductEntity();
        newEntity.setName(productRequestDto.getName());
        newEntity.setPrice(productRequestDto.getPrice());
        return newEntity;
    }
}
