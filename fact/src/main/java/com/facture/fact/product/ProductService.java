package com.facture.fact.product;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product save(Product p) { return repo.save(p); }

    public List<Product> all() { return repo.findAll(); }
}