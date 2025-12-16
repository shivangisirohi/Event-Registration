package com.ss.event.service;


import com.ss.event.dto.CategoryDetailsDTO;
import com.ss.event.model.CategoryDetails;
import com.ss.event.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    // Injects the repository to access category data from the database
        private final CategoryRepository categoryRepository;

    /**
     * Fetches and returns all categories present in the system.
     *
     * @return List of CategoryDetails
     */
        @Override
        public List<CategoryDetails> getAllCategories() {
            return categoryRepository.findAll();
        }
    /**
     * Creates a new category if it does not already exist.
     *
     * @param dto the category details (including name) sent from client
     * @return saved CategoryDetails entity
     * @throws RuntimeException if a category with the same name already exists
     */
    @Override
        public CategoryDetails createCategory(CategoryDetailsDTO dto) {
        // Check for duplicate category name (Enum to String comparison)
            categoryRepository.findByName(dto.getName()).ifPresent(existing -> {
                throw new RuntimeException("Category with name " + dto.getName().name() + " already exists.");
            });

        // Create and set the new category entity
            CategoryDetails category = new CategoryDetails();
            category.setName(dto.getName());

            return categoryRepository.save(category);
        }
    }
    
