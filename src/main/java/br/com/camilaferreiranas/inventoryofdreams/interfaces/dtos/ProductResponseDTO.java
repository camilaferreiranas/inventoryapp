package br.com.camilaferreiranas.inventoryofdreams.interfaces.dtos;

import br.com.camilaferreiranas.inventoryofdreams.domain.enums.Category;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductResponseDTO(UUID id, String title, String description, BigDecimal price, Category category, Boolean isPurchased) {
}
