package se.dakowall.ee.spring.controller;


import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.dakowall.ee.spring.exceptions.ProductNotFoundException;
import se.dakowall.ee.spring.model.Product;
import se.dakowall.ee.spring.service.ProductService;

import java.util.Optional;

@RestController
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping("/find")
    public ResponseEntity<Product> getProductByName(@RequestParam String name) {
        Product product = productService.findByName(name);
        if(product == null) {
            throw new ProductNotFoundException(name);
        }
        return ResponseEntity.ok().body(product);
    }

    @PostMapping("/create")
    public ResponseEntity<Product> create(@RequestBody @Valid Product product) {
        productService.createProduct(product);
        return ResponseEntity.ok(product);
    }
}
