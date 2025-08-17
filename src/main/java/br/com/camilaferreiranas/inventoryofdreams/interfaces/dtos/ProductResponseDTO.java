package br.com.camilaferreiranas.inventoryofdreams.interfaces.dtos;

import br.com.camilaferreiranas.inventoryofdreams.domain.enums.Category;

import java.math.BigDecimal;

public record ProductResponseDTO(String title, String description, BigDecimal price, Category category, Boolean isPurchased) {
}
