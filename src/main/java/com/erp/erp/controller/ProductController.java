package com.erp.erp.controller;

import com.erp.erp.model.Product.dtos.ProductCreateDto;
import com.erp.erp.model.Product.dtos.ProductDto;
import com.erp.erp.repository.ProductRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/product")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping
    public ProductDto Create(ProductCreateDto dto) {
        return productRepository.CreateAsync(dto);
    }

    @GetMapping
    public ProductDto GetById(long id) {
        return productRepository.GetById(id);
    }
}
