package br.com.camilaferreiranas.inventoryofdreams.infrastructure.persistence;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "inventory")
public class InventoryEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String title;
    private String description;
    private BigDecimal total;

    @OneToMany
    private List<ProductEntity> products;
}
