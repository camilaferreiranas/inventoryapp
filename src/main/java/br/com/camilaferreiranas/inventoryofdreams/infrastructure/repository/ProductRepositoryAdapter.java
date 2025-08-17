package br.com.camilaferreiranas.inventoryofdreams.infrastructure.repository;

import br.com.camilaferreiranas.inventoryofdreams.domain.builders.ProductBuilder;
import br.com.camilaferreiranas.inventoryofdreams.domain.exceptions.ProductNotFoundException;
import br.com.camilaferreiranas.inventoryofdreams.domain.model.Product;
import br.com.camilaferreiranas.inventoryofdreams.domain.repository.ProductRepository;
import br.com.camilaferreiranas.inventoryofdreams.infrastructure.mapper.ProductMapper;
import br.com.camilaferreiranas.inventoryofdreams.infrastructure.persistence.ProductEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class ProductRepositoryAdapter implements ProductRepository {


    private static final Logger log = LoggerFactory.getLogger(ProductRepositoryAdapter.class);
    private final ProductRepositoryJpa repositoryJpa;
    private final ProductMapper mapper;

    public ProductRepositoryAdapter(ProductRepositoryJpa repositoryJpa, ProductMapper mapper) {
        this.repositoryJpa = repositoryJpa;
        this.mapper = mapper;
    }

    @Override
    public void save(Product product) {
        log.info("## Saving product: {}", product.getTitle());
        Product productToSaveDomain = new ProductBuilder()
                .title(product.getTitle())
                .description(product.getDescription())
                .category(product.getCategory())
                .price(product.getPrice())
                .purchased(product.getPurchased())
                .build();
        ProductEntity productEntity = mapper.toEntity(productToSaveDomain);
        repositoryJpa.save(productEntity);
        log.info("Product saved");
    }

    @Override
    public List<Product> listAll() {
        log.info("Retrieving list of all products available ");
        return repositoryJpa.findAll().stream()
                .map(mapper::toDomain).toList();
    }

    @Override
    public Product findById(UUID id) {
        Optional<Product> productEntity = getProductEntity(id);
        return productEntity.orElseThrow(() -> new ProductNotFoundException("Product not found"));
    }

    @Override
    public void delete(UUID id) {
        Product productToDelete = getProductEntity(id).orElseThrow(() ->
                new ProductNotFoundException("It is not possible delete a product that not exists"));
        var productEntityToDelete = mapper.toEntity(productToDelete);
        repositoryJpa.delete(productEntityToDelete);
    }

    private Optional<Product> getProductEntity(UUID id) {
        return repositoryJpa.findById(id).map(mapper::toDomain);
    }


}
