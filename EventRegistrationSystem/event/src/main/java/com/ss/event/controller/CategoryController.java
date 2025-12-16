package com.ss.event.controller;

import com.ss.event.dto.CategoryDetailsDTO;
import com.ss.event.model.CategoryDetails;
import com.ss.event.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    @PostMapping
    public ResponseEntity<CategoryDetails> createCategory(@RequestBody CategoryDetailsDTO dto) {
        return ResponseEntity.ok(categoryService.createCategory(dto));
    }

    @GetMapping
    public ResponseEntity<List<CategoryDetails>> getAllCategories() {
        return ResponseEntity.ok(categoryService.getAllCategories());
    }
}
