package com.shop.catalog.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.shop.catalog.entity.Product;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProductResponse(Long id, String name, BigDecimal price, BigDecimal oldPrice, String category,
                              String imageUrl) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getOldPrice(),
                product.getCategory(),
                product.getImageUrl()
        );
    }
}
