package com.example.mob1_final_project_deema_al_maqadma_23230766.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.mob1_final_project_deema_al_maqadma_23230766.data.entity.BookEntity;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.repository.BookRepository;

import java.util.List;

/**
 * الـ ViewModel لإدارة بيانات الواجهة وحمايتها أثناء تدوير الشاشة.
 */
public class BookViewModel extends AndroidViewModel {

    private final BookRepository repository;
    private final LiveData<List<BookEntity>> allBooks;
    private final LiveData<List<BookEntity>> deletedBooks;

    public BookViewModel(@NonNull Application application) {
        super(application);
        repository = new BookRepository(application);
        allBooks = repository.getAllBooks();
        deletedBooks = repository.getDeletedBooks();
    }

    public LiveData<List<BookEntity>> getAllBooks() {
        return allBooks;
    }

    public LiveData<BookEntity> getBookById(int bookId) {
        return repository.getBookById(bookId);
    }

    public LiveData<List<BookEntity>> getDeletedBooks() {
        return deletedBooks;
    }

    public void insertBook(BookEntity book) {
        repository.insertBook(book);
    }

    public void updateBook(BookEntity book) {
        repository.updateBook(book);
    }

    public void softDeleteBook(int bookId) {
        repository.softDeleteBook(bookId);
    }

    public void restoreBook(int bookId) {
        repository.restoreBook(bookId);
    }

    public void deleteBookPermanently(BookEntity book) {
        repository.deleteBookPermanently(book);
    }
}