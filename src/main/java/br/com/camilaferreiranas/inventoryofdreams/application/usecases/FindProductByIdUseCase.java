package br.com.camilaferreiranas.inventoryofdreams.application.usecases;

import br.com.camilaferreiranas.inventoryofdreams.domain.repository.ProductRepository;
import br.com.camilaferreiranas.inventoryofdreams.interfaces.dtos.ProductResponseDTO;
import org.springframework.stereotype.Service;

import java.util.UUID;

import static br.com.camilaferreiranas.inventoryofdreams.interfaces.mappers.ProductToResponseDtoMapper.toProductResponse;

@Service
public class FindProductByIdUseCase {


    private final ProductRepository repository;

    public FindProductByIdUseCase(ProductRepository repository) {
        this.repository = repository;
    }

    public ProductResponseDTO execute(UUID id) {
        var repository = this.repository.findById(id);

        return toProductResponse(repository);
    }


}
