package dev.sespinal.productservice.controller;

import dev.sespinal.productservice.dto.ProductRequest;
import dev.sespinal.productservice.dto.ProductResponse;
import dev.sespinal.productservice.model.Product;
import dev.sespinal.productservice.repository.ProductRepository;
import dev.sespinal.productservice.service.ProductService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

  private final ProductService service;
  private final ProductRepository productRepository;

  public ProductController(ProductService service, ProductRepository productRepository) {
    this.service = service;
    this.productRepository = productRepository;
  }

  @GetMapping
  public ResponseEntity<List<ProductResponse>> findAll(
      @RequestParam(required = false) String name) {
    return ResponseEntity.ok(service.findAll(name));
  }

//  @GetMapping("/{id}")
//  public ResponseEntity<ProductResponse> findById(@PathVariable Long id) {
//    return ResponseEntity.ok(service.findById(id));
//  }

  @GetMapping("/{id}")
  public ResponseEntity<Product> getProductById(@PathVariable Long id) {
    return productRepository.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ProductResponse> update(@PathVariable Long id,
      @Valid @RequestBody ProductRequest request) {
    return ResponseEntity.ok(service.update(id, request));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }

  /*GetMapping("/summaries")
  public ResponseEntity<List<ProductSummaryResponse>> findAllAndSummary() {
    return ResponseEntity.ok(service.findAllAndSummary());
  }@*/
}