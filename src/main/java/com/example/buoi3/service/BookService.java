package com.example.buoi3.service;

import com.example.buoi3.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>();
    private int autoId = 1;

    public BookService() {
        addBook(new Book(0, "Clean Code", "Robert C. Martin"));
        addBook(new Book(0, "Effective Java", "Joshua Bloch"));
        addBook(new Book(0, "Domain-Driven Design", "Eric Evans"));
        addBook(new Book(0, "The Pragmatic Programmer", "Andrew Hunt & David Thomas"));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public void addBook(Book book) {
        book.setId(autoId++);
        books.add(book);
    }

    public Book findById(int id) {
        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void updateBook(Book book) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == book.getId()) {
                books.set(i, book);
                break;
            }
        }
    }

    public void deleteBook(int id) {
        books.removeIf(b -> b.getId() == id);
    }
}
