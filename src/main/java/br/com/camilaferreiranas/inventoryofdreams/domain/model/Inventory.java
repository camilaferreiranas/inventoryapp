package br.com.camilaferreiranas.inventoryofdreams.domain.model;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class Inventory {

    private UUID id;
    private String title;
    private String description;
    private BigDecimal total;
    private List<Product> products;


    public Inventory() {
    }


    public Inventory(UUID id, String title, String description, BigDecimal total, List<Product> products) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.total = total;
        this.products = products;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
