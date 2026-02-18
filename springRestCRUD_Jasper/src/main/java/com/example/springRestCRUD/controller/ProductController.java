package com.example.springRestCRUD.controller;


import com.example.springRestCRUD.entity.Product;
import com.example.springRestCRUD.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return productService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id){
        return  productService.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product){
        return  ResponseEntity.ok(productService.create(product));
    }
    @PutMapping("/{id}")
    public  ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product){
        return  ResponseEntity.ok(productService.update(id, product));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/productName")
    public List<Product> getAllProductsByName(){
        return productService.getByNameDesc();
    }

    @GetMapping("/productName/{stockQuantity}")
    public List<Product> getAllProductsByName(@PathVariable Integer stockQuantity){
        return productService.getByStockAndName(stockQuantity);
    }

    @GetMapping("/name/{name}")
    public List<Product> getAllProductsByName(@PathVariable String name){
        return productService.getByName(name);
    }

    @GetMapping("/searchByNameAndPrice")
    public List<Product> getAllProductsByNameAndPrice(@RequestParam(required = false , defaultValue = "less") String name,
                                                      @RequestParam(defaultValue = "0.0") BigDecimal minPrice,
                                                      @RequestParam BigDecimal maxPrice
    ){
        return productService.getByNameAndPrice(name, minPrice, maxPrice);
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam(required = false) String name,
                                                      @RequestParam(required = false) Long categoryId,
                                                      @RequestParam(required = false) BigDecimal minPrice,
                                                      @RequestParam (required = false)BigDecimal maxPrice
    ){
        return productService.searchProducts(name, categoryId, minPrice, maxPrice);
    }

    @GetMapping("/advancedSearch")
    public Page<Product> searchProductsAdvanced(@RequestParam(required = false) String name,
                                                @RequestParam(required = false) Long categoryId,
                                                @RequestParam(required = false) BigDecimal minPrice,
                                                @RequestParam (required = false)BigDecimal maxPrice,
                                                @RequestParam(defaultValue = "0") int page,
                                                @RequestParam(defaultValue = "10") int size,
                                                @RequestParam(defaultValue = "id") String sortBy,
                                                @RequestParam(defaultValue = "asc") String direction
    ){
        return productService.searchProductsAdvanced(name, categoryId, minPrice, maxPrice, page, size, sortBy, direction);
    }

}
