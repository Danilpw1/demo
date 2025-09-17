package com.example.demo.repository;

import com.example.demo.entity.ProductEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {
    private int id;
    private final List<ProductEntity> productEntities = new ArrayList<>();

    public ProductEntity addProduct(ProductEntity productEntity) {
        productEntity.setId(id);
        productEntities.add(productEntity);
        id++;

        return productEntity;
    }

    public List<ProductEntity> getAllProducts() {
        return productEntities;
    }

    public Optional<ProductEntity> getProductById(int id) {
        return productEntities.stream()
                .filter(productEntity -> productEntity.getId() == id)
                .findFirst();
    }

    public Boolean removeProductById(int id) {
        Optional<ProductEntity> productOptional = this.getProductById(this.id);

        if (productOptional.isEmpty()) {
            throw new IllegalArgumentException();
        }

        return productEntities.remove(productOptional.get());
    }

    public ProductEntity updateProductById(int id, ProductEntity newProductEntity) {
        Optional<ProductEntity> productOptional = this.getProductById(id);

        if (productOptional.isEmpty()) {
            throw new IllegalArgumentException();
        }

        ProductEntity productEntity = productOptional.get();
        productEntity.setName(newProductEntity.getName());
        productEntity.setPrice(newProductEntity.getPrice());

        return productEntity;
    }
}
