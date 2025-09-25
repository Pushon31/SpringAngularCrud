package com.tclk.angularspringcrud.controller;

import com.tclk.angularspringcrud.DTO.ProductDTO;
import com.tclk.angularspringcrud.Repository.ProductRepository;
import com.tclk.angularspringcrud.entity.Product;
import com.tclk.angularspringcrud.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")

public class ProductController {
    private final ProductService productService;

    // Create
    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO dto) {
        return ResponseEntity.ok(productService.createProduct(dto));
    }

    // Read all
    @GetMapping("/getList")
    public ResponseEntity<List<ProductDTO>> getAllProducts(@RequestParam(name = "active",required = false)Boolean active) {
        List<ProductDTO> productList = new ArrayList<>();
        if (active==null) {
            productList = productService.getProductByStatus(active);
        } else {
            productList = productService.getAllProducts();
        }
        return ResponseEntity.ok(productList);
    }

    // Read one
    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long id, @RequestBody ProductDTO dto) {
        return ResponseEntity.ok(productService.updateProduct(id, dto));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

}



