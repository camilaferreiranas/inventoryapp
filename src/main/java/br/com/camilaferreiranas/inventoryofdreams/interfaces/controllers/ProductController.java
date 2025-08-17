package br.com.camilaferreiranas.inventoryofdreams.interfaces.controllers;

import br.com.camilaferreiranas.inventoryofdreams.application.usecases.CreateProductUseCase;
import br.com.camilaferreiranas.inventoryofdreams.application.usecases.ListProductsUseCase;
import br.com.camilaferreiranas.inventoryofdreams.interfaces.dtos.ProductRequestDTO;
import br.com.camilaferreiranas.inventoryofdreams.interfaces.dtos.ProductResponseDTO;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/product")
public class ProductController {


    private static final Logger log = LoggerFactory.getLogger(ProductController.class);
    private final CreateProductUseCase createProductUseCase;
    private final ListProductsUseCase listProductsUseCase;

    public ProductController(CreateProductUseCase createProductUseCase, ListProductsUseCase listProductsUseCase) {
        this.createProductUseCase = createProductUseCase;
        this.listProductsUseCase = listProductsUseCase;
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
}
