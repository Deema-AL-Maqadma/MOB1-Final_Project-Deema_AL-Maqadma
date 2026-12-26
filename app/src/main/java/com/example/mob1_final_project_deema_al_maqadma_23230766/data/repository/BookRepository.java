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

    public BookRepository(Application application) {
        LexiconDatabase database = LexiconDatabase.getDatabase(application);
        bookDao = database.bookDao();
        allBooks = bookDao.getAllBooks();
    }

    public LiveData<List<BookEntity>> getAllBooks() {
        return allBooks;
    }

    public LiveData<BookEntity> getBookById(int bookId) {
        return bookDao.getBookById(bookId);
    }

    public void insertBook(BookEntity book) {
        LexiconDatabase.databaseWriteExecutor.execute(() -> bookDao.insertBook(book));
    }

    public void updateBook(BookEntity book) {
        LexiconDatabase.databaseWriteExecutor.execute(() -> bookDao.updateBook(book));
    }

    public void deleteBook(BookEntity book) {
        LexiconDatabase.databaseWriteExecutor.execute(() -> bookDao.deleteBook(book));
    }
}