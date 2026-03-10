package com.facture.fact.invoice;

import com.facture.fact.product.Product;
import com.facture.fact.product.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepo;
    private final InvoiceLineRepository lineRepo;
    private final ProductRepository productRepo;

    public InvoiceService(InvoiceRepository invoiceRepo,InvoiceLineRepository lineRepo,ProductRepository productRepo) {
        this.invoiceRepo = invoiceRepo;
        this.lineRepo = lineRepo;
        this.productRepo = productRepo;
    }

    // Create empty invoice
    public Invoice createInvoice() {
        Invoice invoice = new Invoice();
        invoice.setDate(LocalDate.now());
        invoice.setTotalHT(0);
        invoice.setTotalTVA(0);
        invoice.setTotalTTC(0);

        return invoiceRepo.save(invoice);
    }

    // Add product to existing invoice
    public Invoice addProduct(Long invoiceId, Long productId, int quantity) {

        Invoice invoice = invoiceRepo.findById(invoiceId).orElseThrow();
        Product product = productRepo.findById(productId).orElseThrow();

        InvoiceLine line = new InvoiceLine();
        line.setInvoice(invoice);
        line.setProduct(product);
        line.setQuantity(quantity);
        line.setPriceHT(product.getPriceHT());
        line.setTvaRate(product.getTvaRate());

        line.calculateTotals();

        lineRepo.save(line);

        // update invoice totals
        invoice.setTotalHT(invoice.getTotalHT() + line.getTotalHT());
        invoice.setTotalTVA(invoice.getTotalTVA() + line.getTotalTVA());
        invoice.setTotalTTC(invoice.getTotalTTC() + line.getTotalTTC());

        return invoiceRepo.save(invoice);
    }
    public Invoice getInvoice(Long id) {
    return invoiceRepo.findById(id).orElseThrow();
    }
}