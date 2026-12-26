package com.example.mob1_final_project_deema_al_maqadma_23230766.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.mob1_final_project_deema_al_maqadma_23230766.data.dao.BookDao;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.database.LexiconDatabase;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.entity.BookEntity;

import java.util.List;

/**
 * المستودع (Repository) لعزل الـ ViewModel عن تفاصيل قاعدة البيانات.
 */
public class BookRepository {

    private final BookDao bookDao;
    private final LiveData<List<BookEntity>> allBooks;
    private final LiveData<List<BookEntity>> deletedBooks;

    public BookRepository(Application application) {
        LexiconDatabase database = LexiconDatabase.getDatabase(application);
        bookDao = database.bookDao();
        allBooks = bookDao.getAllBooks();
        deletedBooks = bookDao.getDeletedBooks();
    }

    public LiveData<List<BookEntity>> getAllBooks() {
        return allBooks;
    }

    public LiveData<BookEntity> getBookById(int bookId) {
        return bookDao.getBookById(bookId);
    }

    public LiveData<List<BookEntity>> getDeletedBooks() {
        return deletedBooks;
    }

    public void insertBook(BookEntity book) {
        LexiconDatabase.databaseWriteExecutor.execute(() -> bookDao.insertBook(book));
    }

    public void updateBook(BookEntity book) {
        LexiconDatabase.databaseWriteExecutor.execute(() -> bookDao.updateBook(book));
    }

    public void softDeleteBook(int bookId) {
        LexiconDatabase.databaseWriteExecutor.execute(() -> bookDao.softDeleteBook(bookId));
    }

    public void restoreBook(int bookId) {
        LexiconDatabase.databaseWriteExecutor.execute(() -> bookDao.restoreBook(bookId));
    }

    public void deleteBookPermanently(BookEntity book) {
        LexiconDatabase.databaseWriteExecutor.execute(() -> bookDao.deleteBookPermanently(book));
    }
}