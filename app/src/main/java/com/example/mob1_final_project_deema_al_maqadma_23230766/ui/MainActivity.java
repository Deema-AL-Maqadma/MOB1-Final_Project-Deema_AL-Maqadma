package com.example.mob1_final_project_deema_al_maqadma_23230766.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mob1_final_project_deema_al_maqadma_23230766.R;
import com.example.mob1_final_project_deema_al_maqadma_23230766.adapter.BookAdapter;
import com.example.mob1_final_project_deema_al_maqadma_23230766.utils.LayoutPrefsManager;
import com.example.mob1_final_project_deema_al_maqadma_23230766.viewmodel.BookViewModel;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/**
 * الشاشة الرئيسية: تعرض كتب Room عبر RecyclerView وتدعم التبديل بين Linear و Grid.
 */
public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_BOOK_ID = "extra_book_id";

    private MaterialToolbar topAppBar;
    private RecyclerView rvBooks;
    private MaterialButton btnToggleLayout;
    private FloatingActionButton fabAddBook;

    private BookAdapter bookAdapter;
    private LayoutPrefsManager prefsManager;

    private boolean isGridLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefsManager = new LayoutPrefsManager(this);
        isGridLayout = prefsManager.isGridMode();

        initViews();
        setupRecyclerView();
        setupViewModelObserver();
        setupListeners();
    }

    // ربط عناصر الواجهة
    private void initViews() {
        topAppBar = findViewById(R.id.topAppBar);
        rvBooks = findViewById(R.id.rvBooks);
        btnToggleLayout = findViewById(R.id.btnToggleLayout);
        fabAddBook = findViewById(R.id.fabAddBook);
    }

    // إعداد RecyclerView وتطبيق نمط العرض المحفوظ في SharedPreferences
    private void setupRecyclerView() {
        bookAdapter = new BookAdapter(book -> {
            Intent intent = new Intent(MainActivity.this, BookDetailsActivity.class);
            intent.putExtra(EXTRA_BOOK_ID, book.getId());
            startActivity(intent);
        });
        rvBooks.setAdapter(bookAdapter);
        applyLayoutManager(isGridLayout);
    }

    // مراقبة التحديثات الحية من ViewModel/LiveData
    private void setupViewModelObserver() {
        BookViewModel bookViewModel = new ViewModelProvider(this).get(BookViewModel.class);
        bookViewModel.getAllBooks().observe(this, books -> bookAdapter.setBooks(books));
    }

    // فتح شاشة سلة المحذوفات من القائمة العلوية أو بالضغطة الطويلة على زر التبديل
    private void openTrashScreen() {
        Intent intent = new Intent(MainActivity.this, TrashActivity.class);
        startActivity(intent);
    }

    // ربط أزرار التبديل والإضافة وسلة المحذوفات
    private void setupListeners() {
        btnToggleLayout.setOnClickListener(v -> {
            isGridLayout = !isGridLayout;
            prefsManager.saveGridMode(isGridLayout);
            applyLayoutManager(isGridLayout);

            String modeMessage = isGridLayout ? "Switched to Grid View" : "Switched to Linear View";
            Toast.makeText(this, modeMessage, Toast.LENGTH_SHORT).show();
        });

        fabAddBook.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditBookActivity.class);
            startActivity(intent);
        });

        topAppBar.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.action_open_trash) {
                openTrashScreen();
                return true;
            }
            return false;
        });

        btnToggleLayout.setOnLongClickListener(v -> {
            openTrashScreen();
            return true;
        });
    }

    // تطبيق Linear أو Grid وتحديث نص زر التبديل
    private void applyLayoutManager(boolean gridMode) {
        if (gridMode) {
            rvBooks.setLayoutManager(new GridLayoutManager(this, 2));
            btnToggleLayout.setText(R.string.linear_view);
        } else {
            rvBooks.setLayoutManager(new LinearLayoutManager(this));
            btnToggleLayout.setText(R.string.grid_view);
        }
        bookAdapter.setGridMode(gridMode);
    }
}