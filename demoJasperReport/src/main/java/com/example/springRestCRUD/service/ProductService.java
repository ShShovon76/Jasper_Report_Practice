package com.example.springRestCRUD.service;

import com.example.springRestCRUD.entity.Product;
import com.example.springRestCRUD.repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final FileStorageService fileStorageService;

    public Product createWithImage(Product product, MultipartFile [] multipartFiles) throws IOException {
        List<String> urls = new ArrayList<>();
        for (MultipartFile file : multipartFiles){
            urls.add(fileStorageService.saveFile(file));
        }

        product.setImageUrls(urls);
        return productRepository.save(product);
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Optional<Product> getById(Long id) {
        return productRepository.findById(id);
    }

    public Product create(Product product) {
        return productRepository.save(product);
    }

    public Product update(Long id, Product updatedProduct) {
        Product existing = productRepository.findById(id).orElseThrow(() -> new RuntimeException("product not found with ID: " + id));

//       existing.setName(updatedProduct.getName());
//       existing.setDescription(updatedProduct.getDescription());
//       existing.setPrice(updatedProduct.getPrice());
//       existing.setStockQuantity(updatedProduct.getStockQuantity());
//       existing.setCategory(updatedProduct.getCategory());
//       existing.setAvailable(updatedProduct.getAvailable());
//       existing.setReleaseDate(updatedProduct.getReleaseDate());
//       existing.setImageUrls(updatedProduct.getImageUrls());
//       existing.setRating(updatedProduct.getRating());

        BeanUtils.copyProperties(updatedProduct, existing);

        return productRepository.save(existing);
    }

    public  void delete(Long id){
        productRepository.deleteById(id);
    }

    public List<Product> getByNameDesc( ){
        return productRepository.findByOrderByNameDesc();
    }

    public List<Product> getByStockAndName( Integer stock){
        return productRepository.findByStockQuantityGreaterThanOrderByNameDesc(stock);
    }

    public List<Product> getByName(String name ){
        return productRepository.getByName(name);
    }

    public List<Product> getByNameAndPrice(String name, BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.getByNameandPriceBetween(name, minPrice, maxPrice);
    }


    public List<Product> searchProducts(String name, Long categoryId, BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.searchProducts(name, categoryId, minPrice, maxPrice);
    }


    public Page<Product> searchProductsAdvanced(String name, Long categoryId, BigDecimal minPrice, BigDecimal maxPrice, int page,
                                        int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return productRepository.searchProductsAdvanced(name, categoryId, minPrice, maxPrice, pageable);
    }
}