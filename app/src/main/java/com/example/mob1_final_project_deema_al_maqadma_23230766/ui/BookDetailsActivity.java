package com.example.mob1_final_project_deema_al_maqadma_23230766.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.mob1_final_project_deema_al_maqadma_23230766.R;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.local.Book;
import com.example.mob1_final_project_deema_al_maqadma_23230766.viewmodel.BookViewModel;

public class BookDetailsActivity extends AppCompatActivity {

    private String bookTitle, webUrl, author, category, desc;
    private int bookId, imageRes;
    private BookViewModel viewModel;
    private EditText etNotes;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_details);

        viewModel = new ViewModelProvider(this).get(BookViewModel.class);

        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvAuthor = findViewById(R.id.tvDetailAuthor);
        TextView tvCategory = findViewById(R.id.tvDetailCategory);
        TextView tvDesc = findViewById(R.id.tvDetailDesc);
        etNotes = findViewById(R.id.etDetailNotes);
        Button btnWeb = findViewById(R.id.btnOpenWeb);
        Button btnShare = findViewById(R.id.btnShareQuote);
        Button btnSaveNotes = findViewById(R.id.btnSaveNotes);
        Button btnDelete = findViewById(R.id.btnDeleteBook);

        // 1. استقبال البيانات عبر Explicit Intent
        Intent incoming = getIntent();
        bookId = incoming.getIntExtra("BOOK_ID", -1);
        bookTitle = incoming.getStringExtra("BOOK_TITLE");
        author = incoming.getStringExtra("BOOK_AUTHOR");
        category = incoming.getStringExtra("BOOK_CATEGORY");
        desc = incoming.getStringExtra("BOOK_DESC");
        String notes = incoming.getStringExtra("BOOK_NOTES");
        webUrl = incoming.getStringExtra("BOOK_URL");
        imageRes = incoming.getIntExtra("BOOK_IMAGE", R.drawable.ic_launcher_background);

        tvTitle.setText(bookTitle);
        tvAuthor.setText("By " + author);
        tvCategory.setText(category);
        tvDesc.setText(desc);
        etNotes.setText(notes);

        // 2. النية الضمنية الأولى: فتح موقع المرجع الخارجي (ACTION_VIEW)
        btnWeb.setOnClickListener(v -> {
            if (webUrl != null && !webUrl.isEmpty()) {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(webUrl));
                startActivity(browserIntent);
            }
        });

        // 3. النية الضمنية الثانية: مشاركة ملخص الكتاب (ACTION_SEND)
        btnShare.setOnClickListener(v -> {
            String shareBody = "Check out this book: " + bookTitle + "\nSummary: " + desc;
            ShareCompat.IntentBuilder.from(this)
                    .setType("text/plain")
                    .setChooserTitle("Share Book Summary")
                    .setText(shareBody)
                    .startChooser();
        });

        // 4. تعديل الملاحظات في قاعدة البيانات Room (CRUD: Update)
        btnSaveNotes.setOnClickListener(v -> {
            String updatedNotes = etNotes.getText().toString();
            Book updatedBook = new Book(bookTitle, author, category, desc, updatedNotes, webUrl, imageRes);
            updatedBook.setId(bookId);
            viewModel.update(updatedBook); // حفظ التعديل في قاعدة البيانات الحقيقية
            Toast.makeText(this, "Notes updated in Room Database!", Toast.LENGTH_SHORT).show();
            finish();
        });

        // 5. حذف الكتاب نهائياً من قاعدة البيانات Room (CRUD: Delete)
        btnDelete.setOnClickListener(v -> {
            Book bookToDelete = new Book(bookTitle, author, category, desc, etNotes.getText().toString(), webUrl, imageRes);
            bookToDelete.setId(bookId);
            viewModel.delete(bookToDelete); // حذف السجل من SQLite
            Toast.makeText(this, "Book deleted successfully from Room!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}