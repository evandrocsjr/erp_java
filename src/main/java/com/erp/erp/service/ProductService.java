package com.erp.erp.service;

import com.erp.erp.model.Product.dtos.ProductCreateDto;
import com.erp.erp.model.Product.dtos.ProductDto;
import com.erp.erp.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService implements ProductRepository {

    @Override
    public ProductDto CreateAsync(ProductCreateDto dto) {
        return new ProductDto(dto.name());
    }

    @Override
    public ProductDto GetById(long id) {
        return new ProductDto("teste");
    }
}
