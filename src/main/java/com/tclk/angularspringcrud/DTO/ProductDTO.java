package com.tclk.angularspringcrud.DTO;

import com.tclk.angularspringcrud.entity.Product;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private Long id;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private Boolean available;
    private String supplierEmail;
    private LocalDate manufactureDate;
    private LocalDate createdAt;
    @Enumerated(EnumType.STRING)
    private ProductDTO.Category category;          // enum কে String হিসেবে নেওয়া সহজ হয়
    private List<String> tags;
    private String description;
    private String longDescription;

    public enum Category {
        ELECTRONICS,CLOTHING,BOOKS,FOOD,OTHERS
    }
}
