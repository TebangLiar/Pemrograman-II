package com.example.modul07.dao;

import javafx.collections.ObservableList;
import com.example.modul07.model.Book;

public interface BookDao {
    void addBook(Book book);
    ObservableList<Book> findAllBooks();
    void updateBook(Book book);
    void deleteBook(int bookId);
}