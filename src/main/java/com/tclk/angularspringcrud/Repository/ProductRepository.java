package com.tclk.angularspringcrud.Repository;

import com.tclk.angularspringcrud.DTO.ProductDTO;
import com.tclk.angularspringcrud.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {


    List<ProductDTO> findByAvailable(Boolean available);
    List<ProductDTO> findByCategory(ProductDTO category);
    List<ProductDTO> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
}
