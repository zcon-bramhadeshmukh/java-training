package com.example.restapi.services;

import com.example.restapi.dao.BookRepository;
import com.example.restapi.entities.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return (List<Book>) this.bookRepository.findAll();
    }

    public Book getBookById(int id) {
        Book book = null;
        try {
            book = this.bookRepository.findById(id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return book;
    }

    public Book addBook(Book b) {
        return this.bookRepository.save(b);
    }

    public void deleteBook(int id) {
        bookRepository.deleteById(id);
    }

    public void updateBook(Book book, int id) {
        try {
            book.setId(id);
            bookRepository.save(book);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
