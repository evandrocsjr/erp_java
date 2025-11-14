package com.erp.erp.repository;

import com.erp.erp.model.Product.dtos.ProductCreateDto;
import com.erp.erp.model.Product.dtos.ProductDto;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository {

    ProductDto CreateAsync(ProductCreateDto dto);

    ProductDto GetById(long id);
}
