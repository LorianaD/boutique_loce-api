package com.loriana.boutiqueloce.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.loriana.boutiqueloce.entity.Product;
import com.loriana.boutiqueloce.service.ProductService;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:4200") // ← autorise Angular
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // GET /api/produits → liste tous les produits
    @GetMapping
    public List<Product> getAll() {
        return service.findAll();
    }

    // GET /api/produits/1 → un produit par id
    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
        return service.findById(id)
            .map(ResponseEntity::ok)           // trouvé → 200 OK
            .orElse(ResponseEntity.notFound().build()); // pas trouvé → 404
    }

    // GET /api/produits/search?q=clavier
    @GetMapping("/search")
    public List<Product> search(@RequestParam String q) {
        return service.search(q);
    }
}