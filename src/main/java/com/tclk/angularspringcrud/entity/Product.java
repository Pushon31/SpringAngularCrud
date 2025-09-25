package com.tclk.angularspringcrud.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@Service

@NoArgsConstructor
@AllArgsConstructor

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private Boolean available;
    private String supplierEmail;
    private LocalDate manufactureDate;
    private LocalDate createdAt;
    @Enumerated(EnumType.STRING)
    private Category category;
    @ElementCollection
    private List<String> tags;
    @Lob
    private String description;
    @Column(columnDefinition = "TEXT")
    private String longDescription;
    public enum Category {
        ELECTRONICS,CLOTHING,BOOKS,FOOD,OTHERS
    }

}
