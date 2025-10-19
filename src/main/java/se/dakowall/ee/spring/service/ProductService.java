package se.dakowall.ee.spring.service;

import org.springframework.stereotype.Service;
import se.dakowall.ee.spring.exceptions.ProductNotFoundException;
import se.dakowall.ee.spring.model.Product;
import se.dakowall.ee.spring.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product createProduct(Product product) {
        return repository.save(product);
    }

    public Product findByName(String name) {
        return repository.findByName(name)
                .orElseThrow(() -> new ProductNotFoundException(name));
    }
}

