package com.shop.catalog.service;

import com.shop.catalog.dtos.ProductResponse;
import com.shop.catalog.entity.Product;
import com.shop.catalog.exception.ProductNotFoundException;
import com.shop.catalog.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Page<ProductResponse> list(String category, Pageable pageable) {
        Page<Product> page;
        if (category == null) {
            page = productRepository.findAll(pageable);
        } else {
            page = productRepository.findByCategory(category, pageable);
        }

        return page.map(ProductResponse::from);
    }

    public ProductResponse get(Long id) {
        return productRepository.findById(id)
                .map(ProductResponse::from)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
}
