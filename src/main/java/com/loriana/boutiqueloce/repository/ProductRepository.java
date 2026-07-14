package com.loriana.boutiqueloce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.loriana.boutiqueloce.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>
{
    // Spring génère automatiquement ces méthodes CRUD :
    // findAll()       → tous les produits
    // findById(id)    → un produit par id
    // save(produit)   → créer ou modifier
    // deleteById(id)  → supprimer

    // On peut aussi ajouter des méthodes personnalisées
    // Spring les génère depuis le nom de la méthode !

    List<Product> findByNameContainingIgnoreCase(String name);
    // ↑ génère : SELECT * FROM produits WHERE LOWER(nom) LIKE %nom%

    List<Product> findByStockGreaterThan(int stock);
    // ↑ génère : SELECT * FROM produits WHERE stock > ?
}
