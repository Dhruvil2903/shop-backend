package com.shop.catalog.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private BigDecimal oldPrice;
    private BigDecimal price;
    private String description;
    private String category;
    private String imageUrl;

    @Version
    private Long version;

    protected Product(){

    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public Long getId() {
        return id;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getOldPrice() {
        return oldPrice;
    }

    public Long getVersion() {
        return version;
    }
}
