package br.com.camilaferreiranas.inventoryofdreams.domain.builders;

import br.com.camilaferreiranas.inventoryofdreams.domain.enums.Category;
import br.com.camilaferreiranas.inventoryofdreams.domain.model.Product;

import java.math.BigDecimal;
import java.util.UUID;

public interface IProductBuilder {


    IProductBuilder id(UUID id);
    IProductBuilder title(String title);
    IProductBuilder description(String description);
    IProductBuilder category(Category category);
    IProductBuilder price(BigDecimal price);
    IProductBuilder purchased(Boolean purchased);
    Product build();
}
