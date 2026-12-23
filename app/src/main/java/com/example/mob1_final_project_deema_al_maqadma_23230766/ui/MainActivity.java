package com.example.mob1_final_project_deema_al_maqadma_23230766.ui;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mob1_final_project_deema_al_maqadma_23230766.R;
import com.example.mob1_final_project_deema_al_maqadma_23230766.adapter.BookAdapter;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.local.Book;
import com.example.mob1_final_project_deema_al_maqadma_23230766.utils.PreferenceHelper;
import com.example.mob1_final_project_deema_al_maqadma_23230766.viewmodel.BookViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    private BookViewModel bookViewModel;
    private RecyclerView recyclerView;
    private BookAdapter adapter;
    private Button btnToggle;
    private boolean isGrid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.rvBooks);
        btnToggle = findViewById(R.id.btnToggleLayout);
        FloatingActionButton fabAdd = findViewById(R.id.fabAddBook);

        adapter = new BookAdapter(this);
        recyclerView.setAdapter(adapter);

        // 1. استرجاع نمط العرض المحفوظ من SharedPreferences
        isGrid = PreferenceHelper.isGridLayout(this);
        applyLayoutManager();

        // 2. ربط الـ ViewModel ومراقبة الـ LiveData (تحديث الواجهة تلقائياً عند أي تغيير)
        bookViewModel = new ViewModelProvider(this).get(BookViewModel.class);
        bookViewModel.getAllBooks().observe(this, books -> {
            if (books != null && books.isEmpty()) {
                // إضافة كتب أولية إذا كانت قاعدة البيانات جديدة وفارغة
                populateInitialBooks();
            } else {
                adapter.setBooks(books);
            }
        });

        // 3. برمجة زر التبديل بين Linear و Grid وحفظ الاختيار
        btnToggle.setOnClickListener(v -> {
            isGrid = !isGrid;
            PreferenceHelper.setLayoutMode(MainActivity.this, isGrid);
            applyLayoutManager();
            Toast.makeText(this, isGrid ? "Switched to Grid View" : "Switched to Linear View", Toast.LENGTH_SHORT).show();
        });

        // 4. زر إضافة كتاب جديد (CRUD: Insert)
        fabAdd.setOnClickListener(v -> showQuickAddDialog());
    }

    @SuppressLint("SetTextI18n")
    private void applyLayoutManager() {
        if (isGrid) {
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
            btnToggle.setText("Linear View");
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            btnToggle.setText("Grid View");
        }
    }

    private void populateInitialBooks() {
        bookViewModel.insert(new Book("Clean Code", "Robert C. Martin", "Software", "A Handbook of Agile Software Craftsmanship.", "Must read for every developer.", "https://www.oreilly.com", R.drawable.ic_launcher_background));
        bookViewModel.insert(new Book("The Pragmatic Programmer", "Andrew Hunt", "Engineering", "Your Journey to Mastery in Software.", "Focus on continuous improvement.", "https://pragprog.com", R.drawable.ic_launcher_background));
        bookViewModel.insert(new Book("Android Programming", "Bill Phillips", "Mobile Dev", "The Big Nerd Ranch Guide for Android.", "Covers Room, ViewModel and Intents.", "https://bignerdranch.com", R.drawable.ic_launcher_background));
        bookViewModel.insert(new Book("Design Patterns", "Erich Gamma", "Architecture", "Elements of Reusable Object-Oriented Software.", "GoF Classic Patterns reference.", "https://wikipedia.org", R.drawable.ic_launcher_background));
    }

    private void showQuickAddDialog() {
        // حوار بسيط وسريع لإضافة كتاب جديد إلى الـ Room Database
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Quick Add Book");
        builder.setMessage("Add a new sample programming book to your library database?");
        builder.setPositiveButton("Add", (dialog, which) -> {
            Book newBook = new Book("Refactoring", "Martin Fowler", "Architecture", "Improving the Design of Existing Code.", "New book added to library.", "https://martinfowler.com", R.drawable.ic_launcher_background);
            bookViewModel.insert(newBook);
            Toast.makeText(this, "Book added to Room DB!", Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}