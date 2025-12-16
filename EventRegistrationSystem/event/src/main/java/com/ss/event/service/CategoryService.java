package com.ss.event.service;

import com.ss.event.dto.CategoryDetailsDTO;
import com.ss.event.model.CategoryDetails;

import java.util.List;

/**
 * CategoryService defines the operations related to Category management.
 */
public interface CategoryService {
    /**
     * Retrieves all categories available.
     * @return list of CategoryDetails
     */
    List<CategoryDetails> getAllCategories();
    /**
     * Creates a new category based on the given DTO.
     * @param dto category data to be saved
     * @return the created CategoryDetails entity
     */
    CategoryDetails createCategory (CategoryDetailsDTO dto);
}
