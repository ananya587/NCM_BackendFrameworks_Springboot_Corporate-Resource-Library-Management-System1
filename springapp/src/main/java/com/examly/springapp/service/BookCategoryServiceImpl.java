package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    private final BookCategoryRepo repository;

    public BookCategoryServiceImpl(BookCategoryRepo repository) {
        this.repository = repository;
    }

    @Override
    public BookCategory addCategory(BookCategory category) {
        return repository.save(category);
    }

    @Override
    public List<BookCategory> getAllCategories() {
        return repository.findAll();
    }

    @Override
    public BookCategory getCategoryById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public BookCategory updateCategory(Long id, BookCategory category) {
        BookCategory existing = repository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setCategoryName(category.getCategoryName());
        return repository.save(existing);
    }

    @Override
    public boolean deleteCategory(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
    
    @Override
    public Page<BookCategory> getCategoriesWithPagination(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return repository.findAll(pageable);
    }
}
