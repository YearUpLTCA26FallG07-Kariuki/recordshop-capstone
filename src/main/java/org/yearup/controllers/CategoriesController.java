package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Category;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;

import java.util.List;

// @RestController tells Spring Boot this class handles web API requests and returns JSON data
@RestController

// @RequestMapping ("categories") sets the base URL path for every endpoint here
@RequestMapping("categories")

// @CrossOrigin allows our separate frontend website to communicate with this backend API
@CrossOrigin
public class CategoriesController
{
    private CategoryService categoryService;
    private ProductService productService;

    // @Autowired uses Dependency Injection so Spring can automatically provide both services
    @Autowired
    public CategoriesController(CategoryService categoryService, ProductService productService)
    {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    // GET http://localhost:8080/categories
    // Public endpoint that returns all categories
    @GetMapping
    public List<Category> getAll()
    {
        return categoryService.getAllCategories();
    }

    // GET http://localhost:8080/categories/{id}
    // Locates one category by its ID or returns 404 Not Found
    @GetMapping("{id}")
    public Category getById(@PathVariable int id)
    {
        Category category = categoryService.getById(id);

        if (category == null)
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        return category;
    }

    // DELETE http://localhost:8080/categories/{id}
    // Deletes a category by ID (Admin only) and returns HTTP 204 No Content
    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id)
    {
        Category existing = categoryService.getById(id);

        if (existing == null)
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        categoryService.delete(id);

        return ResponseEntity.noContent().build();
    }
}