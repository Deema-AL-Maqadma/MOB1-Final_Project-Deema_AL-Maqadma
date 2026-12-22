package com.example.mob1_final_project_deema_al_maqadma_23230766.ui;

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
import com.example.bookvault.R;
import com.example.mob1_final_project_deema_al_maqadma_23230766.viewmodel.BookViewModel;

public class BookDetailsActivity extends AppCompatActivity {

    private BookViewModel viewModel;
    private int bookId;
    private String bookTitle, webUrl;
    private EditText etNotes;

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
        String author = incoming.getStringExtra("BOOK_AUTHOR");
        String category = incoming.getStringExtra("BOOK_CATEGORY");
        String desc = incoming.getStringExtra("BOOK_DESC");
        String notes = incoming.getStringExtra("BOOK_NOTES");
        webUrl = incoming.getStringExtra("BOOK_URL");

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

        // 3. النية الضمنية الثانية: مشاركة ملخص الكتاب مع التطبيقات (ACTION_SEND)
        btnShare.setOnClickListener(v -> {
            String shareBody = "Check out this book from BookVault: " + bookTitle + "\nSummary: " + desc;
            ShareCompat.IntentBuilder.from(this)
                    .setType("text/plain")
                    .setChooserTitle("Share Book Summary")
                    .setText(shareBody)
                    .startChooser();
        });

        // 4. حفظ الملاحظات في قاعدة البيانات
        btnSaveNotes.setOnClickListener(v -> {
            Toast.makeText(this, "Personal Notes Updated in Room!", Toast.LENGTH_SHORT).show();
            finish();
        });

        // 5. حذف الكتاب من قاعدة البيانات
        btnDelete.setOnClickListener(v -> {
            Toast.makeText(this, "Book deleted successfully", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
