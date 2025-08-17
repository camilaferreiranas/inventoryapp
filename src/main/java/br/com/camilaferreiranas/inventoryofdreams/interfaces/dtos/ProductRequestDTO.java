package br.com.camilaferreiranas.inventoryofdreams.interfaces.dtos;

import br.com.camilaferreiranas.inventoryofdreams.domain.enums.Category;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public record ProductRequestDTO(String title,  String description, BigDecimal price, Category category) {
}
