package com.loriana.boutiqueloce.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.loriana.boutiqueloce.entity.Product;
import com.loriana.boutiqueloce.repository.ProductRepository;

@Service    // ← Spring crée et gère cette instance
public class ProductService {
    // Injection par constructeur (meilleure pratique que @Autowired sur le champ)
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // ── Récupérer tous les produits ──
    public List<Product> findAll() {
        return repository.findAll();
    }

    // ── Récupérer un produit par id ──
    public Optional<Product> findById(Long id) {
        return repository.findById(id);
    }

    // ── Rechercher par nom ──
    public List<Product> search(String query) {
        return repository.findByNameContainingIgnoreCase(query);
    }

    // ── Produits en stock seulement ──
    public List<Product> findDisponibles() {
        return repository.findByStockGreaterThan(0);
    }
}
