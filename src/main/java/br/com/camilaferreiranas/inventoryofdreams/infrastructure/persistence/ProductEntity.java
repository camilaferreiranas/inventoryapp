package br.com.camilaferreiranas.inventoryofdreams.infrastructure.persistence;

import br.com.camilaferreiranas.inventoryofdreams.domain.enums.Category;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "product")
@Data
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String description;
    private String title;

    @Enumerated(EnumType.STRING)
    private Category category;
    private BigDecimal price;
    private Boolean isPurchased;
}
