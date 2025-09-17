package com.example.inventory.service;

import com.example.inventory.entity.Supplier;
import com.example.inventory.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SupplierService {
    private final SupplierRepository repo;

    public SupplierService(SupplierRepository repo) { this.repo = repo; }

    public Supplier save(Supplier supplier) { return repo.save(supplier); }
    public List<Supplier> findAll() { return repo.findAll(); }
    public Supplier findById(Long id) { return repo.findById(id).orElseThrow(() -> new RuntimeException("Supplier not found")); }
    public void delete(Long id) { repo.deleteById(id); }
}
