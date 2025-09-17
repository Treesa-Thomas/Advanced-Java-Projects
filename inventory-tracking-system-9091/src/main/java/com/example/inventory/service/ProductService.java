package com.example.inventory.service;

import com.example.inventory.entity.Product;
import com.example.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) { this.repo = repo; }

    public Product save(Product product) { return repo.save(product); }
    public List<Product> findAll() { return repo.findAll(); }
    public Product findById(Long id) { return repo.findById(id).orElseThrow(() -> new RuntimeException("Product not found")); }
    public void delete(Long id) { repo.deleteById(id); }
    public List<Product> findBySupplier(Long supplierId) { return repo.findBySupplier_SupplierId(supplierId); }
}
