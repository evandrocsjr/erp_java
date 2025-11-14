package com.erp.erp.model.Product;

import jakarta.persistence.Entity;

@Entity
public class ProductModel {
    private final String name;

    public ProductModel(String name) {
        this.name = ValidateName(name);
    }

    public String getName() {
        return name;
    }

    private String ValidateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }

        return name;
    }

}
