package br.com.camilaferreiranas.inventoryofdreams.domain.model;

import br.com.camilaferreiranas.inventoryofdreams.domain.enums.Category;

import java.math.BigDecimal;
import java.util.UUID;

public class Product {


    private UUID id;
    private String title;
    private String description;

    private Category category;
    private BigDecimal price;
    private Boolean isPurchased;


    public Product() {
    }

    public Product(UUID id, String title, String description, Category category, BigDecimal price, Boolean isPurchased) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
        this.isPurchased = isPurchased;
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

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Boolean getPurchased() {
        return isPurchased;
    }

    public void setPurchased(Boolean purchased) {
        isPurchased = purchased;
    }
}
