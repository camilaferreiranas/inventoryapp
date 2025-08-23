package br.com.camilaferreiranas.inventoryofdreams.interfaces.controllers;

import br.com.camilaferreiranas.inventoryofdreams.application.usecases.CreateProductUseCase;
import br.com.camilaferreiranas.inventoryofdreams.application.usecases.FindProductByIdUseCase;
import br.com.camilaferreiranas.inventoryofdreams.application.usecases.ListProductsUseCase;
import br.com.camilaferreiranas.inventoryofdreams.interfaces.dtos.ProductRequestDTO;
import br.com.camilaferreiranas.inventoryofdreams.interfaces.dtos.ProductResponseDTO;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/product")
public class ProductController {


    private static final Logger log = LoggerFactory.getLogger(ProductController.class);
    private final CreateProductUseCase createProductUseCase;
    private final ListProductsUseCase listProductsUseCase;
    private final FindProductByIdUseCase findProductByIdUseCase;

    public ProductController(CreateProductUseCase createProductUseCase, ListProductsUseCase listProductsUseCase, FindProductByIdUseCase findProductByIdUseCase) {
        this.createProductUseCase = createProductUseCase;
        this.listProductsUseCase = listProductsUseCase;
        this.findProductByIdUseCase = findProductByIdUseCase;
    }


    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody ProductRequestDTO dto) {
        log.info("## Product Controller: {}", dto);
        createProductUseCase.execute(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> listAll() {
        return ResponseEntity.ok(listProductsUseCase.execute());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> findById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(findProductByIdUseCase.execute(id));
    }
}
