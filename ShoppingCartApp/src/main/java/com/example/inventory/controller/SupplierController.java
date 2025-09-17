package com.example.inventory.controller;

import com.example.inventory.entity.Supplier;
import com.example.inventory.service.SupplierService;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {
    private final SupplierService service;

    public SupplierController(SupplierService service) { this.service = service; }

    @PostMapping
    public Supplier create(@Valid @RequestBody Supplier supplier) { return service.save(supplier); }

    @GetMapping
    public List<Supplier> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public Supplier getById(@PathVariable Long id) { return service.findById(id); }

    @PutMapping("/{id}")
    public Supplier update(@PathVariable Long id, @Valid @RequestBody Supplier supplier) {
        supplier.setSupplierId(id);
        return service.save(supplier);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
