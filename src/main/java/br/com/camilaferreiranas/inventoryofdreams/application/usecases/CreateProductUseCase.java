package br.com.camilaferreiranas.inventoryofdreams.application.usecases;

import br.com.camilaferreiranas.inventoryofdreams.domain.builders.ProductBuilder;
import br.com.camilaferreiranas.inventoryofdreams.domain.model.Product;
import br.com.camilaferreiranas.inventoryofdreams.domain.repository.ProductRepository;
import br.com.camilaferreiranas.inventoryofdreams.interfaces.dtos.ProductRequestDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CreateProductUseCase {


    private static final Logger log = LoggerFactory.getLogger(CreateProductUseCase.class);
    private final ProductRepository repository;

    public CreateProductUseCase(ProductRepository repository) {
        this.repository = repository;
    }

    public void execute(ProductRequestDTO dto) {
        log.info("## Use Case: {}", dto);
        Product product = new ProductBuilder()
                .title(dto.title())
                .description(dto.description())
                .price(dto.price())
                .category(dto.category())
                .build();
        repository.save(product);
    }
}
