package br.com.camilaferreiranas.inventoryofdreams.application.usecases;

import br.com.camilaferreiranas.inventoryofdreams.domain.model.Product;
import br.com.camilaferreiranas.inventoryofdreams.domain.repository.ProductRepository;
import br.com.camilaferreiranas.inventoryofdreams.interfaces.dtos.ProductResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListProductsUseCase {

    private final ProductRepository repository;

    public ListProductsUseCase(ProductRepository repository) {
        this.repository = repository;
    }

    public List<ProductResponseDTO> execute() {
        return repository.listAll().stream()
                .map(product -> new ProductResponseDTO(product.getTitle(), product.getDescription(),
                        product.getPrice(), product.getCategory(), product.getPurchased())).toList();
    }
}
