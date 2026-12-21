package com.example.bookvault.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.bookvault.data.local.Book;
import com.example.bookvault.data.repository.BookRepository;
import java.util.List;

public class BookViewModel extends AndroidViewModel {

    private final BookRepository repository;
    private final LiveData<List<Book>> allBooks;

    public BookViewModel(@NonNull Application application) {
        super(application);
        repository = new BookRepository(application);
        allBooks = repository.getAllBooks();
    }

    public LiveData<List<Book>> getAllBooks() { return allBooks; }

    public LiveData<List<Book>> searchBooks(String query) {
        return repository.searchBooks(query);
    }

    public LiveData<List<Book>> filterByCategory(String category) {
        return repository.getBooksByCategory(category);
    }

    public void insert(Book book) { repository.insert(book); }
    public void update(Book book) { repository.update(book); }
    public void delete(Book book) { repository.delete(book); }
}
