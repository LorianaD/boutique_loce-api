package com.loriana.boutiqueloce.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity                          // ← cette classe = une table BDD
@Table(name = "products")      // ← nom de la table
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;              // ← clé primaire auto-incrémentée

    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private BigDecimal price;     // ← BigDecimal pour les prix (pas double !)

    private String imageUrl;

    private int stock;

    // ── Constructeur vide (obligatoire pour JPA) ──
    public Product() {}

    // ── Constructeur complet ──
    public Product(String name, String description,
                    BigDecimal price, String imageUrl, int stock) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.stock = stock;
    }

    // ── Getters & Setters ──
    public Long       getId()          { return id; }
    public String     getName()         { return name; }
    public void       setName(String n)  { this.name = n; }
    public String     getDescription() { return description; }
    public void       setDescription(String d) { this.description = d; }
    public BigDecimal getPrice()         { return price; }
    public void       setPrice(BigDecimal p) { this.price = p; }
    public String     getImageUrl()    { return imageUrl; }
    public void       setImageUrl(String u) { this.imageUrl = u; }
    public int        getStock()        { return stock; }
    public void       setStock(int s)  { this.stock = s; }
}