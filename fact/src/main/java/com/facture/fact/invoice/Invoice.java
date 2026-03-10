package com.facture.fact.invoice;

import com.facture.fact.client.Client;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.util.List;

import java.time.LocalDate;

@Entity
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private double totalHT;
    private double totalTVA;
    private double totalTTC;

    @ManyToOne
    private Client client;

    public Invoice() {}

    public Long getId() { return id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public double getTotalHT() { return totalHT; }
    public void setTotalHT(double totalHT) { this.totalHT = totalHT; }

    public double getTotalTVA() { return totalTVA; }
    public void setTotalTVA(double totalTVA) { this.totalTVA = totalTVA; }

    public double getTotalTTC() { return totalTTC; }
    public void setTotalTTC(double totalTTC) { this.totalTTC = totalTTC; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<InvoiceLine> lines;
}