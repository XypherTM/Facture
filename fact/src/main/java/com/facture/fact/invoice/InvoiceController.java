package com.facture.fact.invoice;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

    private final InvoiceService service;

    public InvoiceController(InvoiceService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Invoice create() {
        return service.createInvoice();
    }

    @PostMapping("/add-product")
    public Invoice addProduct(
            @RequestParam Long invoiceId,
            @RequestParam Long productId,
            @RequestParam int quantity) {

        return service.addProduct(invoiceId, productId, quantity);
    }
    @GetMapping("/{id}")
    public Invoice getInvoice(@PathVariable Long id) {
    return service.getInvoice(id);
    }
}