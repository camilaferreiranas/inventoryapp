package br.com.camilaferreiranas.inventoryofdreams.domain.repository;

import br.com.camilaferreiranas.inventoryofdreams.domain.model.Product;

import java.util.List;
import java.util.UUID;

public interface ProductRepository {


    void save(Product product);
    List<Product> listAll();
    Product findById(UUID id);
    void delete(UUID id);
}
