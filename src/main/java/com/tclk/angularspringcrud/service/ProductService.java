package com.tclk.angularspringcrud.service;

import com.tclk.angularspringcrud.DTO.ProductDTO;
import com.tclk.angularspringcrud.Repository.ProductRepository;
import com.tclk.angularspringcrud.entity.Product;
import com.tclk.angularspringcrud.mapper.ProductMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service

@Transactional
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepo) {
        this.productRepository = productRepo;
    }

    // Create
    public ProductDTO createProduct(ProductDTO dto) {
        Product product = ProductMapper.toEntity(dto);
        return ProductMapper.toDTO(productRepository.save(product));
    }

    // Read all
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Read one
    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with id: " + id));
        return ProductMapper.toDTO(product);
    }

    // Update
    public ProductDTO updateProduct(Long id, ProductDTO dto) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with id: " + id));

        existing.setName(dto.getName());
        existing.setPrice(dto.getPrice());
        existing.setQuantity(dto.getQuantity());
        existing.setAvailable(dto.getAvailable());
        existing.setSupplierEmail(dto.getSupplierEmail());
        existing.setManufactureDate(dto.getManufactureDate());
        existing.setCreatedAt(dto.getCreatedAt());
        if (dto.getCategory() != null) {
            existing.setCategory(Product.Category.valueOf(dto.getCategory().name()));
        }
        existing.setTags(dto.getTags());
        existing.setDescription(dto.getDescription());
        existing.setLongDescription(dto.getLongDescription());

        return ProductMapper.toDTO(productRepository.save(existing));
    }

    // Delete
    public void deleteProduct(Long id) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with id: " + id));
        productRepository.delete(existing);
    }

    public List<ProductDTO> getProductByStatus(Boolean active) {
        return productRepository.findByAvailable(active);
    }
}
