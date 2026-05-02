package com.example.library.service;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LibraryService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    @Autowired
    public LibraryService(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @PostConstruct
    public void initDatabase() {
        if (authorRepository.count() == 0) {
            for (int i = 1; i <= 10; i++) {
                Author author = new Author("Author " + i, "author" + i + "@example.com");
                authorRepository.save(author);
                
                Book book = new Book("Book Title " + i, "ISBN-000" + i, author);
                bookRepository.save(book);
            }
        }
    }

    public List<Book> getAllBooksWithAuthors() {
        return bookRepository.findAllBooksWithAuthors();
    }
    
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    @Transactional
    public void saveBook(Book book) {
        try {
            bookRepository.save(book);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("Integrity violation: Ensure ISBN is unique and Author is valid.");
        }
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }
}
