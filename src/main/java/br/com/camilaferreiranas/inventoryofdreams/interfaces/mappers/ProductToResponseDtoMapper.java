package br.com.camilaferreiranas.inventoryofdreams.interfaces.mappers;


import br.com.camilaferreiranas.inventoryofdreams.domain.model.Product;
import br.com.camilaferreiranas.inventoryofdreams.interfaces.dtos.ProductResponseDTO;

public class ProductToResponseDtoMapper {


    public static ProductResponseDTO toProductResponse(Product product) {
        return new ProductResponseDTO(product.getId(), product.getTitle(), product.getDescription(),
                product.getPrice(), product.getCategory(), product.getPurchased());
    }
}
