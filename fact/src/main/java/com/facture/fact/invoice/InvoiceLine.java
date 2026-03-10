package com.facture.fact.invoice;

import com.facture.fact.product.Product;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class InvoiceLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;
    private double priceHT;
    private double tvaRate;

    private double totalHT;
    private double totalTVA;
    private double totalTTC;

    @ManyToOne
    @JsonBackReference
    private Invoice invoice;

    @ManyToOne
    private Product product;

    public InvoiceLine() {}

    public Long getId() { return id; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPriceHT() { return priceHT; }
    public void setPriceHT(double priceHT) { this.priceHT = priceHT; }

    public double getTvaRate() { return tvaRate; }
    public void setTvaRate(double tvaRate) { this.tvaRate = tvaRate; }

    public double getTotalHT() { return totalHT; }
    public void setTotalHT(double totalHT) { this.totalHT = totalHT; }

    public double getTotalTVA() { return totalTVA; }
    public void setTotalTVA(double totalTVA) { this.totalTVA = totalTVA; }

    public double getTotalTTC() { return totalTTC; }
    public void setTotalTTC(double totalTTC) { this.totalTTC = totalTTC; }

    public Invoice getInvoice() { return invoice; }
    public void setInvoice(Invoice invoice) { this.invoice = invoice; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public void calculateTotals() {

    this.totalHT = this.priceHT * this.quantity;
    this.totalTVA = this.totalHT * (this.tvaRate / 100);
    this.totalTTC = this.totalHT + this.totalTVA;

}
}