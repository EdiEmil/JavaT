package com.example.nobsv2.product.model;

import lombok.Getter;

// for update product method, the execute method can take only one parameter and I created
// this class to help with that
@Getter
public class UpdateProductCommand {

    private Integer id;

    public Integer getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    private Product product;

    public UpdateProductCommand(Integer id, Product product) {
        this.id = id;
        this.product = product;
    }
}
