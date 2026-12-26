package com.example.mob1_final_project_deema_al_maqadma_23230766.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.mob1_final_project_deema_al_maqadma_23230766.R;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.entity.BookEntity;
import com.example.mob1_final_project_deema_al_maqadma_23230766.viewmodel.BookViewModel;

import java.util.Locale;

/**
 * شاشة تفاصيل الكتاب: تعرض البيانات، تحفظ الملاحظات، تنفذ Implicit Intents، وتطلب تأكيد الحذف.
 */
public class BookDetailsActivity extends AppCompatActivity {

    private ImageView ivDetailCover;
    private TextView tvDetailTitle, tvDetailAuthor, tvDetailMeta, tvDetailDescription;
    private EditText etPersonalNotes;
    private Button btnSaveNotes, btnOpenUrl, btnShareBook, btnEditBook, btnDeleteBook;

    private BookViewModel bookViewModel;
    private BookEntity currentBook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_details);

        int bookId = getIntent().getIntExtra(MainActivity.EXTRA_BOOK_ID, -1);
        if (bookId == -1) {
            Toast.makeText(this, "Book not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initViews();
        observeBookDetails(bookId);
        setupActions();
    }

    private void initViews() {
        ivDetailCover = findViewById(R.id.ivDetailCover);
        tvDetailTitle = findViewById(R.id.tvDetailTitle);
        tvDetailAuthor = findViewById(R.id.tvDetailAuthor);
        tvDetailMeta = findViewById(R.id.tvDetailMeta);
        tvDetailDescription = findViewById(R.id.tvDetailDescription);
        etPersonalNotes = findViewById(R.id.etPersonalNotes);
        btnSaveNotes = findViewById(R.id.btnSaveNotes);
        btnOpenUrl = findViewById(R.id.btnOpenUrl);
        btnShareBook = findViewById(R.id.btnShareBook);
        btnEditBook = findViewById(R.id.btnEditBook);
        btnDeleteBook = findViewById(R.id.btnDeleteBook);
    }

    private void observeBookDetails(int bookId) {
        bookViewModel = new ViewModelProvider(this).get(BookViewModel.class);
        bookViewModel.getBookById(bookId).observe(this, book -> {
            if (book == null) return;
            currentBook = book;

            int coverRes = book.getCoverResId() != 0 ? book.getCoverResId() : R.drawable.ic_book_placeholder;
            ivDetailCover.setImageResource(coverRes);

            tvDetailTitle.setText(book.getTitle());
            tvDetailAuthor.setText(book.getAuthor());
            tvDetailMeta.setText(String.format(Locale.US, "%s • %s • ★ %.1f",
                    book.getCategory(), book.getReadingStatus(), book.getRating()));
            tvDetailDescription.setText(book.getDescription());

            if (etPersonalNotes.getText().toString().isEmpty() && book.getPersonalNotes() != null) {
                etPersonalNotes.setText(book.getPersonalNotes());
            }
        });
    }

    private void setupActions() {
        // حفظ الملاحظات الشخصية في Room
        btnSaveNotes.setOnClickListener(v -> {
            if (currentBook == null) return;
            currentBook.setPersonalNotes(etPersonalNotes.getText().toString().trim());
            bookViewModel.updateBook(currentBook);
            Toast.makeText(this, "Notes saved to Room DB", Toast.LENGTH_SHORT).show();
        });

        // Implicit Intent 1: فتح رابط المرجع
        btnOpenUrl.setOnClickListener(v -> {
            if (currentBook == null || currentBook.getResourceUrl() == null || currentBook.getResourceUrl().isEmpty()) {
                Toast.makeText(this, "No reference URL available", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(currentBook.getResourceUrl()));
            startActivity(intent);
        });

        // Implicit Intent 2: مشاركة الكتاب والملاحظات
        btnShareBook.setOnClickListener(v -> {
            if (currentBook == null) return;
            String shareText = currentBook.getTitle() + " by " + currentBook.getAuthor()
                    + "\nNotes: " + etPersonalNotes.getText().toString().trim();
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(shareIntent, "Share Book"));
        });

        // Explicit Intent: فتح شاشة التعديل
        btnEditBook.setOnClickListener(v -> {
            if (currentBook == null) return;
            Intent intent = new Intent(this, AddEditBookActivity.class);
            intent.putExtra(AddEditBookActivity.EXTRA_EDIT_BOOK_ID, currentBook.getId());
            startActivity(intent);
        });

        // تأكيد الحذف عبر AlertDialog قبل الحذف الفعلي
        btnDeleteBook.setOnClickListener(v -> showDeleteConfirmationDialog());
    }

    private void showDeleteConfirmationDialog() {
        if (currentBook == null) return;

        new AlertDialog.Builder(this)
                .setTitle("Confirm Deletion")
                .setMessage("Are you sure you want to delete \"" + currentBook.getTitle() + "\" from LexiconShelf?")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete", (dialog, which) -> {
                    bookViewModel.deleteBook(currentBook);
                    Toast.makeText(this, "Book deleted from Room DB", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .show();
    }
}