package com.example.mob1_final_project_deema_al_maqadma_23230766.data.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.local.AppDatabase;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.local.Book;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.local.BookDao;
import java.util.List;

public class BookRepository {

    private final BookDao bookDao;
    private final LiveData<List<Book>> allBooks;

    public BookRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        bookDao = db.bookDao();
        allBooks = bookDao.getAllBooks();
    }

    public LiveData<List<Book>> getAllBooks() { return allBooks; }

    public LiveData<List<Book>> searchBooks(String query) {
        return bookDao.searchBooks(query);
    }

    public LiveData<List<Book>> getBooksByCategory(String category) {
        return bookDao.getBooksByCategory(category);
    }

    public void insert(Book book) {
        AppDatabase.databaseWriteExecutor.execute(() -> bookDao.insert(book));
    }

    public void update(Book book) {
        AppDatabase.databaseWriteExecutor.execute(() -> bookDao.update(book));
    }

    public void delete(Book book) {
        AppDatabase.databaseWriteExecutor.execute(() -> bookDao.delete(book));
    }
}
