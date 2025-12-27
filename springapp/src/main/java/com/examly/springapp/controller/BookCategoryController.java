package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    private final BookCategoryService service;

    public BookCategoryController(BookCategoryService service) {
        this.service = service;
    }

    // POST: Add a new category
    @PostMapping
    public ResponseEntity<BookCategory> addCategory(@RequestBody(required = false) BookCategory category) {
        if (category == null || category.getCategoryName() == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        BookCategory savedCategory = service.addCategory(category);
        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
    }

    // GET: Get all categories
    @GetMapping
    public ResponseEntity<List<BookCategory>> getAllCategories() {
        List<BookCategory> categories = service.getAllCategories();
        if (categories.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

 
    @GetMapping("/{id}")
public ResponseEntity<Object> getCategoryById(@PathVariable Long id) {
    BookCategory category = service.getCategoryById(id);
    if (category == null) {
        // Return 404 with message
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Book category not found");
    }
    return ResponseEntity.ok(category);
}

    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> updateCategory(@PathVariable Long id,
                                                       @RequestBody BookCategory category) {
        BookCategory updatedCategory = service.updateCategory(id, category);
        if (updatedCategory == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(updatedCategory, HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        boolean deleted = service.deleteCategory(id);
        if (!deleted) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<BookCategory>> getCategoriesWithPagination(@PathVariable int pageNumber,@PathVariable int pageSize) {
        Page<BookCategory> page = service.getCategoriesWithPagination(pageNumber, pageSize);
        return new ResponseEntity<>(page, HttpStatus.OK);
    }
}
