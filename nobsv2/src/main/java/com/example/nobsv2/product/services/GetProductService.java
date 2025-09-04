package com.example.nobsv2.product.services;

import com.example.nobsv2.exceptions.ProductNotFoundException;
import com.example.nobsv2.product.ProductRepository;
import com.example.nobsv2.product.Query;
import com.example.nobsv2.product.model.Product;
import com.example.nobsv2.product.model.ProductDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class GetProductService implements Query<Integer, ProductDTO> {

    private final ProductRepository productRepository;

    public GetProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ResponseEntity<ProductDTO> execute(Integer id) {
       Optional<Product> product = productRepository.findById(id);
       if(product.isPresent()) {
           return ResponseEntity.ok(new ProductDTO(product.get()));
       }else
           throw new ProductNotFoundException();
        //return ResponseEntity.status(HttpStatus.OK).body(product.map(ProductDTO::new).orElse(null));
    }
}
