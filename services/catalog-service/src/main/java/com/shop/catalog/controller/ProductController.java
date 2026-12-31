package com.shop.catalog.controller;

import com.shop.catalog.dtos.ProductResponse;
import com.shop.catalog.entity.Product;
import com.shop.catalog.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public Page<ProductResponse> list(@RequestParam(required = false) String category, @PageableDefault(size = 24, sort = "id") Pageable pageable) {
        return productService.list(category, pageable);
    }

    @GetMapping("{id}")
    public ProductResponse getProduct(@PathVariable Long id){
        return productService.get(id);
    }
}
