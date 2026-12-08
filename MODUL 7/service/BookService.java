package com.example.modul07.service;

import javafx.collections.ObservableList;
import com.example.modul07.dao.BookDao;
import com.example.modul07.dao.impl.BookDaoImpl;
import com.example.modul07.model.Book;

public class BookService {
    private final BookDao bookDao = new BookDaoImpl();

    public void addBook(Book book) {
        validateBook(book);
        bookDao.addBook(book);
    }

    public ObservableList<Book> findAllBooks() {
        return bookDao.findAllBooks();
    }

    public void updateBook(Book book) {
        validateBook(book);
        bookDao.updateBook(book);
    }

    public void deleteBook(int bookId) {
        bookDao.deleteBook(bookId);
    }

    private void validateBook(Book book) {
        if (book.getTitle() == null || book.getTitle().isBlank() ||
                book.getAuthor() == null || book.getAuthor().isBlank() ||
                book.getPrice() <= 0 || book.getStock() < 0) {
            throw new IllegalArgumentException("Please fill all book fields with valid values.");
        }
    }
}