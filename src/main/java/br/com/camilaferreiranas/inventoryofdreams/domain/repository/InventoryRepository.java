package br.com.camilaferreiranas.inventoryofdreams.domain.repository;

import br.com.camilaferreiranas.inventoryofdreams.domain.model.Inventory;
import br.com.camilaferreiranas.inventoryofdreams.domain.model.Product;

import java.util.List;
import java.util.UUID;

public interface InventoryRepository {

    void save(Inventory inventory);
    List<Inventory> listAll();
    Inventory findById(UUID id);
    void delete(UUID id);
    void purchase (List<Product> products);
}
