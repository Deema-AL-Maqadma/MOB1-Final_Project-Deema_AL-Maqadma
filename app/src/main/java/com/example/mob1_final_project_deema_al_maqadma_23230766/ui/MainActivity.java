package com.example.mob1_final_project_deema_al_maqadma_23230766.ui;

import static android.os.Build.VERSION_CODES_FULL.R;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mob1_final_project_deema_al_maqadma_23230766.adapter.BookAdapter;
import com.example.mob1_final_project_deema_al_maqadma_23230766.utils.PreferenceHelper;
import com.example.mob1_final_project_deema_al_maqadma_23230766.viewmodel.BookViewModel;

public class MainActivity extends AppCompatActivity {

    private BookViewModel viewModel;
    private RecyclerView recyclerView;
    private BookAdapter adapter;
    private Button btnToggle;
    private boolean isGrid;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.rvBooks);
        btnToggle = findViewById(R.id.btnToggleLayout);
        EditText etSearch = findViewById(R.id.etSearch);

        // 1. استرجاع حالة العرض المحفوظة من SharedPreferences
        isGrid = PreferenceHelper.isGridLayout(this);
        applyLayoutManager();

        // 2. إعداد الـ Adapter وربط النقر للانتقال لشاشة التفاصيل (Explicit Intent)
        adapter = new BookAdapter(this, book -> {
            Intent intent = new Intent(MainActivity.this, BookDetailsActivity.class);
            intent.putExtra("BOOK_ID", book.getId());
            intent.putExtra("BOOK_TITLE", book.getTitle());
            intent.putExtra("BOOK_AUTHOR", book.getAuthor());
            intent.putExtra("BOOK_CATEGORY", book.getCategory());
            intent.putExtra("BOOK_DESC", book.getDescription());
            intent.putExtra("BOOK_NOTES", book.getPersonalNotes());
            intent.putExtra("BOOK_URL", book.getWebUrl());
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        // 3. ربط الـ ViewModel ومراقبة الـ LiveData
        viewModel = new ViewModelProvider(this).get(BookViewModel.class);
        viewModel.getAllBooks().observe(this, books -> {
            adapter.setBooks(books);
        });

        // 4. زر التبديل بين Linear و Grid وحفظ الاختيار
        btnToggle.setOnClickListener(v -> {
            isGrid = !isGrid;
            PreferenceHelper.setLayoutAsGrid(MainActivity.this, isGrid);
            applyLayoutManager();
            Toast.makeText(this, isGrid ? "Grid View Enabled" : "List View Enabled", Toast.LENGTH_SHORT).show();
        });

        // 5. البحث اللحظي
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int count, int after) {
                viewModel.searchBooks(s.toString()).observe(MainActivity.this, books -> adapter.setBooks(books));
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        // 6. زر إضافة كتاب جديد
        findViewById(R.id.fabAddBook).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddEditBookActivity.class))
        );
    }

    private void applyLayoutManager() {
        if (isGrid) {
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
            btnToggle.setText("List");
            adapter.setGridMode(true);
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            btnToggle.setText("Grid");
            adapter.setGridMode(false);
        }
    }
}