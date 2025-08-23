package br.com.camilaferreiranas.inventoryofdreams.application.usecases;

import br.com.camilaferreiranas.inventoryofdreams.domain.repository.ProductRepository;
import br.com.camilaferreiranas.inventoryofdreams.interfaces.dtos.ProductResponseDTO;
import br.com.camilaferreiranas.inventoryofdreams.interfaces.mappers.ProductToResponseDtoMapper;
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
                .map(ProductToResponseDtoMapper::toProductResponse).toList();
    }
}
