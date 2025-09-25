package com.tclk.angularspringcrud.mapper;

import com.tclk.angularspringcrud.DTO.ProductDTO;
import com.tclk.angularspringcrud.entity.Product;

public class ProductMapper {

    // Entity -> DTO
    public static ProductDTO toDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        dto.setAvailable(product.getAvailable());
        dto.setSupplierEmail(product.getSupplierEmail());
        dto.setManufactureDate(product.getManufactureDate());
        dto.setCreatedAt(product.getCreatedAt());

        // Entity enum -> DTO enum
        if (product.getCategory() != null) {
            dto.setCategory(ProductDTO.Category.valueOf(product.getCategory().name()));
        }

        dto.setTags(product.getTags());
        dto.setDescription(product.getDescription());
        dto.setLongDescription(product.getLongDescription());
        return dto;
    }

    // DTO -> Entity
    public static Product toEntity(ProductDTO dto) {
        Product product = new Product();
        product.setId(dto.getId());
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        product.setAvailable(dto.getAvailable());
        product.setSupplierEmail(dto.getSupplierEmail());
        product.setManufactureDate(dto.getManufactureDate());
        product.setCreatedAt(dto.getCreatedAt());

        // DTO enum -> Entity enum
        if (dto.getCategory() != null) {
            product.setCategory(Product.Category.valueOf(dto.getCategory().name()));
        }

        product.setTags(dto.getTags());
        product.setDescription(dto.getDescription());
        product.setLongDescription(dto.getLongDescription());
        return product;
    }
}
