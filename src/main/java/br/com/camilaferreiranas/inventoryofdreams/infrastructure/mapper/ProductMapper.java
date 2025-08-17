package br.com.camilaferreiranas.inventoryofdreams.infrastructure.mapper;

import br.com.camilaferreiranas.inventoryofdreams.domain.model.Product;
import br.com.camilaferreiranas.inventoryofdreams.infrastructure.persistence.ProductEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product toDomain(ProductEntity entity);
    ProductEntity toEntity(Product domain);
    List<ProductEntity> toEntityList(List<Product> products);
}
