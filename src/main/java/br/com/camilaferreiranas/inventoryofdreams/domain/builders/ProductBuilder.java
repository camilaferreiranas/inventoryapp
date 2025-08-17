package br.com.camilaferreiranas.inventoryofdreams.domain.builders;

import br.com.camilaferreiranas.inventoryofdreams.domain.enums.Category;
import br.com.camilaferreiranas.inventoryofdreams.domain.model.Product;

import java.math.BigDecimal;
import java.util.UUID;

public class ProductBuilder implements IProductBuilder{

    private UUID id;
    private String title;
    private String description;
    private Category category;
    private BigDecimal price;
    private Boolean isPurchased = false;


    @Override
    public IProductBuilder id(UUID id) {
        this.id = id;
        return this;
    }

    @Override
    public IProductBuilder title(String title) {
        this.title = title;
        return this;
    }

    @Override
    public IProductBuilder description(String description) {
        this.description = description;
        return this;
    }

    @Override
    public IProductBuilder category(Category category) {
        this.category = category;
        return this;
    }

    @Override
    public IProductBuilder price(BigDecimal price) {
        this.price = price;
        return this;
    }

    @Override
    public IProductBuilder purchased(Boolean purchased) {
        this.isPurchased = false;
        return this;
    }

    @Override
    public Product build() {
        return new Product(id, title, description, category, price, isPurchased);
    }
}
