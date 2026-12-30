package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;

import java.util.List;

// @RestCont. tells Spring Boot this class handles web API requests and returns JSON data
@RestController

//@RequestMapp. ("categories") sets the base URL path for every endpoint here to http://localhost:8080/categories
@RequestMapping("categories")

//@CrossOrigin allows our seperate frontend website (HTML/JS) to communicate with this backend API without being blocked
@CrossOrigin
public class CatergoriesController
{
    private CategoryService categoryService;
    private ProductService productService;

    //@Autowired uses Dependency Injection so Spring can automatically show CategoryService and ProductService
    @Autowired
    public CategoriesController(CategoryService categoryService, ProductService productService)
    {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    // have http://localhost:8080/categories -> Public endpoint that returns all record shop categories
    @GetMapping
    public List<Category> getAll()
    {
        return categoryService.getAllCategories();
    }

    // have http://locathost:8080/categories/{id}  -> Locates one category by its ID, or returns 404 Not Found if it doesn't exist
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

    //DELETE http://localhost:8080/categories/{id}  -> Delets a category by ID (Admin only and returns HTTP 204 No Content
    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteCategory (@PathVariable int id)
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