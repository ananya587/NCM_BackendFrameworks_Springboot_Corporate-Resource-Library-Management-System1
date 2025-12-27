package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepo repository;

    public BookServiceImpl(BookRepo repository) {
        this.repository = repository;
    }

    @Override
    public Book addBook(Book book) {
        return repository.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    @Override
    public Book getBookById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Book updateBook(Long id, Book book) {
        Book existing = repository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setAvailable(book.getAvailable());
        existing.setBookCategory(book.getBookCategory());
        return repository.save(existing);
    }

    @Override
    public boolean deleteBook(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    @Override
    public List<Book> getBooksByCategory(String categoryName) {
        return repository.findByBookCategory_CategoryName(categoryName);
    }

    @Override
    public List<Book> getBooksByTitle(String title) {
        return repository.findByTitle(title);
    }
}
