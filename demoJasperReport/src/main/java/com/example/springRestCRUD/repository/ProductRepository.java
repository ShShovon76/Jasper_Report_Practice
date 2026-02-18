package com.example.springRestCRUD.repository;

import com.example.springRestCRUD.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Long> {


    List<Product> findByOrderByNameDesc();
    List<Product> findByStockQuantityGreaterThanOrderByNameDesc(Integer stockQuantity);
//    List<Product> findByNameContainingIgnoreCase(String name);


    @Query(value = "select * from products where LOWER(name) LIKE LOWER(CONCAT('%', :name, '%'))", nativeQuery = true)
    List<Product> getByName(@Param("name") String name);


    @Query(value = "select * from products where Lower(name) like Lower(CONCAT('%', :nameParam, '%')) and price between :minPrice and :maxPrice", nativeQuery = true )
    List<Product> getByNameandPriceBetween(@Param("nameParam") String name,
                                           @Param("minPrice")BigDecimal minPrice,
                                           @Param("maxPrice") BigDecimal maxPrice);

    @Query("""
    SELECT p FROM Product p
    WHERE (:nameParam IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :nameParam, '%')))
      AND (:categoryId IS NULL OR p.category.id = :categoryId)
      AND (:minPrice IS NULL OR p.price >= :minPrice)
      AND (:maxPrice IS NULL OR p.price <= :maxPrice)
    """)
    List<Product> searchProducts(
            @Param("nameParam") String name,
            @Param("categoryId") Long categoryId,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice
    );


    @Query("""
    SELECT p FROM Product p
    WHERE (:nameParam IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :nameParam, '%')))
      AND (:categoryId IS NULL OR p.category.id = :categoryId)
      AND (:minPrice IS NULL OR p.price >= :minPrice)
      AND (:maxPrice IS NULL OR p.price <= :maxPrice)
    """)
    Page<Product> searchProductsAdvanced(
            @Param("nameParam") String name,
            @Param("categoryId") Long categoryId,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            Pageable pageable
    );
}
