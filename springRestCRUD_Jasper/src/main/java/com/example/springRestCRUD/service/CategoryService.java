package com.example.springRestCRUD.service;

import com.example.springRestCRUD.entity.Category;
import com.example.springRestCRUD.repository.CategoryRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;


    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    public Optional<Category> getById(Long id) {
        return categoryRepository.findById(id);
    }

    public Category create(Category category) {
        return categoryRepository.save(category);
    }

    public Category update(Long id, Category updatedCategory) {
        Category existing = categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not found with ID: " + id));

        BeanUtils.copyProperties(updatedCategory, existing);

        return categoryRepository.save(existing);
    }


    public  void delete(Long id){
        categoryRepository.deleteById(id);
    }

}
