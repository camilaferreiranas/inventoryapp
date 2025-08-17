package br.com.camilaferreiranas.inventoryofdreams.infrastructure.repository;

import br.com.camilaferreiranas.inventoryofdreams.infrastructure.persistence.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProductRepositoryJpa extends JpaRepository<ProductEntity, UUID> {
}
