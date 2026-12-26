package com.example.mob1_final_project_deema_al_maqadma_23230766.ui;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.mob1_final_project_deema_al_maqadma_23230766.R;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.entity.BookEntity;
import com.example.mob1_final_project_deema_al_maqadma_23230766.viewmodel.BookViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

/**
 * شاشة إضافة كتاب جديد أو تعديل كتاب موجود داخل Room.
 */
public class AddEditBookActivity extends AppCompatActivity {

    public static final String EXTRA_EDIT_BOOK_ID = "extra_edit_book_id";

    private static final String[] CATEGORIES = {
            "Technology", "Medicine", "Psychology", "Philosophy", "Faith", "Literature"
    };
    private static final String[] STATUSES = {
            "To Read", "Reading", "Completed"
    };

    private TextView tvFormTitle;
    private TextInputEditText etTitle, etAuthor, etRating, etResourceUrl, etDescription;
    private Spinner spCategory, spReadingStatus;
    private MaterialButton btnSaveBook;

    private BookViewModel bookViewModel;
    private BookEntity existingBook;
    private int editBookId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_book);

        bookViewModel = new ViewModelProvider(this).get(BookViewModel.class);
        editBookId = getIntent().getIntExtra(EXTRA_EDIT_BOOK_ID, -1);

        initViews();
        setupSpinners();
        loadBookIfEditing();
        setupSaveButton();
    }

    private void initViews() {
        tvFormTitle = findViewById(R.id.tvFormTitle);
        etTitle = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etRating = findViewById(R.id.etRating);
        etResourceUrl = findViewById(R.id.etResourceUrl);
        etDescription = findViewById(R.id.etDescription);
        spCategory = findViewById(R.id.spCategory);
        spReadingStatus = findViewById(R.id.spReadingStatus);
        btnSaveBook = findViewById(R.id.btnSaveBook);
    }

    private void setupSpinners() {
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, CATEGORIES);
        spCategory.setAdapter(categoryAdapter);

        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, STATUSES);
        spReadingStatus.setAdapter(statusAdapter);
    }

    // تحميل بيانات الكتاب في حال الدخول بوضع التعديل
    @SuppressLint("SetTextI18n")
    private void loadBookIfEditing() {
        if (editBookId == -1) {
            etRating.setText("4.5");
            return;
        }
        tvFormTitle.setText("Edit Book");
        bookViewModel.getBookById(editBookId).observe(this, book -> {
            if (book != null && existingBook == null) {
                existingBook = book;
                etTitle.setText(book.getTitle());
                etAuthor.setText(book.getAuthor());
                etRating.setText(String.valueOf(book.getRating()));
                etResourceUrl.setText(book.getResourceUrl());
                etDescription.setText(book.getDescription());
                setSpinnerSelection(spCategory, CATEGORIES, book.getCategory());
                setSpinnerSelection(spReadingStatus, STATUSES, book.getReadingStatus());
            }
        });
    }

    private void setSpinnerSelection(Spinner spinner, String[] items, String value) {
        for (int i = 0; i < items.length; i++) {
            if (items[i].equalsIgnoreCase(value)) {
                spinner.setSelection(i);
                break;
            }
        }
    }

    private void setupSaveButton() {
        btnSaveBook.setOnClickListener(v -> saveBookToRoom());
    }

    private void saveBookToRoom() {
        String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
        String author = etAuthor.getText() != null ? etAuthor.getText().toString().trim() : "";
        String ratingStr = etRating.getText() != null ? etRating.getText().toString().trim() : "4.0";
        String url = etResourceUrl.getText() != null ? etResourceUrl.getText().toString().trim() : "";
        String description = etDescription.getText() != null ? etDescription.getText().toString().trim() : "";

        if (TextUtils.isEmpty(title)) {
            etTitle.setError("Title is required");
            return;
        }
        if (TextUtils.isEmpty(author)) {
            etAuthor.setError("Author is required");
            return;
        }

        float rating;
        try {
            rating = Float.parseFloat(ratingStr);
            if (rating < 0f) rating = 0f;
            if (rating > 5f) rating = 5f;
        } catch (NumberFormatException e) {
            rating = 4.0f;
        }

        String category = (String) spCategory.getSelectedItem();
        String status = (String) spReadingStatus.getSelectedItem();
        int coverRes = mapCategoryToCover(category);

        if (existingBook == null) {
            BookEntity newBook = new BookEntity(
                    title, author, category, description, "", status, rating, url, coverRes);
            bookViewModel.insertBook(newBook);
            Toast.makeText(this, "Book added to LexiconShelf", Toast.LENGTH_SHORT).show();
        } else {
            existingBook.setTitle(title);
            existingBook.setAuthor(author);
            existingBook.setCategory(category);
            existingBook.setDescription(description);
            existingBook.setReadingStatus(status);
            existingBook.setRating(rating);
            existingBook.setResourceUrl(url);
            existingBook.setCoverResId(coverRes);
            bookViewModel.updateBook(existingBook);
            Toast.makeText(this, "Book updated successfully", Toast.LENGTH_SHORT).show();
        }
        finish();
    }

    // ربط التصنيف بصورة افتراضية مناسبة من المجلد
    private int mapCategoryToCover(String category) {
        switch (category) {
            case "Medicine":
                return R.drawable.book_anatomy;
            case "Psychology":
                return R.drawable.book_atomic_habits;
            case "Philosophy":
                return R.drawable.book_meditations;
            case "Faith":
                return R.drawable.book_rahiq;
            case "Literature":
                return R.drawable.book_1984;
            case "Technology":
            default:
                return R.drawable.book_clean_code;
        }
    }
}