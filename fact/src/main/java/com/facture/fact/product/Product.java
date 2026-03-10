package com.facture.fact.product;

import jakarta.persistence.*;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double priceHT;
    private double tvaRate;

    public Product() {}

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPriceHT() { return priceHT; }
    public void setPriceHT(double priceHT) { this.priceHT = priceHT; }

    public double getTvaRate() { return tvaRate; }
    public void setTvaRate(double tvaRate) { this.tvaRate = tvaRate; }
}