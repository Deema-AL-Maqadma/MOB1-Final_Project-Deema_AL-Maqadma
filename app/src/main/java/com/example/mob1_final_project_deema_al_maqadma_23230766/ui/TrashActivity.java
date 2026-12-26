package com.example.mob1_final_project_deema_al_maqadma_23230766.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mob1_final_project_deema_al_maqadma_23230766.R;
import com.example.mob1_final_project_deema_al_maqadma_23230766.adapter.BookAdapter;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.entity.BookEntity;
import com.example.mob1_final_project_deema_al_maqadma_23230766.viewmodel.BookViewModel;

/**
 * شاشة سلة المحذوفات: تعرض الكتب المحذوفة ناعماً وتتيح استرجاعها أو حذفها نهائياً.
 */
public class TrashActivity extends AppCompatActivity {

    private RecyclerView rvTrashBooks;
    private TextView tvEmptyTrash;
    private BookAdapter trashAdapter;
    private BookViewModel bookViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trash);

        rvTrashBooks = findViewById(R.id.rvTrashBooks);
        tvEmptyTrash = findViewById(R.id.tvEmptyTrash);
        rvTrashBooks.setLayoutManager(new LinearLayoutManager(this));

        bookViewModel = new ViewModelProvider(this).get(BookViewModel.class);

        trashAdapter = new BookAdapter(this::showRestoreDialog);
        rvTrashBooks.setAdapter(trashAdapter);

        observeDeletedBooks();
    }

    private void observeDeletedBooks() {
        bookViewModel.getDeletedBooks().observe(this, books -> {
            trashAdapter.setBooks(books);
            boolean isEmpty = books == null || books.isEmpty();
            tvEmptyTrash.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
            rvTrashBooks.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        });
    }

    // حوار استرجاع الكتاب إلى المكتبة الرئيسية
    private void showRestoreDialog(BookEntity book) {
        new AlertDialog.Builder(this)
                .setTitle("Restore Book")
                .setMessage("Restore \"" + book.getTitle() + "\" back to LexiconShelf?")
                .setNegativeButton("Delete Permanently", (dialog, which) -> showPermanentDeleteDialog(book))
                .setPositiveButton("Restore", (dialog, which) -> {
                    bookViewModel.restoreBook(book.getId());
                    Toast.makeText(this, "Book restored", Toast.LENGTH_SHORT).show();
                })
                .show();
    }

    // حوار تأكيد الحذف النهائي من قاعدة البيانات
    private void showPermanentDeleteDialog(BookEntity book) {
        new AlertDialog.Builder(this)
                .setTitle("Permanent Delete")
                .setMessage("Permanently remove \"" + book.getTitle() + "\"? This cannot be undone.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete Forever", (dialog, which) -> {
                    bookViewModel.deleteBookPermanently(book);
                    Toast.makeText(this, "Deleted permanently", Toast.LENGTH_SHORT).show();
                })
                .show();
    }
}