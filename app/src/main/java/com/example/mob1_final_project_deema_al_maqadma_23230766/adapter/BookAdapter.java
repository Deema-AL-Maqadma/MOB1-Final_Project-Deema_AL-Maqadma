package com.example.mob1_final_project_deema_al_maqadma_23230766.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mob1_final_project_deema_al_maqadma_23230766.R;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.local.Book;
import com.example.mob1_final_project_deema_al_maqadma_23230766.ui.BookDetailsActivity;
import java.util.ArrayList;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    private final Context context;
    private List<Book> books = new ArrayList<>();

    public BookAdapter(Context context) {
        this.context = context;
    }

    public static class BookViewHolder extends RecyclerView.ViewHolder {
        ImageView ivThumb;
        TextView tvTitle, tvAuthor, tvCategory;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);
            ivThumb = itemView.findViewById(R.id.ivBookThumb);
            tvTitle = itemView.findViewById(R.id.tvBookTitle);
            tvAuthor = itemView.findViewById(R.id.tvBookAuthor);
            tvCategory = itemView.findViewById(R.id.tvBookCategory);
        }
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book current = books.get(position);

        holder.tvTitle.setText(current.getTitle());
        holder.tvAuthor.setText(current.getAuthor());
        holder.tvCategory.setText(current.getCategory());
        holder.ivThumb.setImageResource(current.getImageRes());

        // فتح شاشة التفاصيل بـ Explicit Intent وتمرير كافة البيانات
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, BookDetailsActivity.class);
            intent.putExtra("BOOK_ID", current.getId());
            intent.putExtra("BOOK_TITLE", current.getTitle());
            intent.putExtra("BOOK_AUTHOR", current.getAuthor());
            intent.putExtra("BOOK_CATEGORY", current.getCategory());
            intent.putExtra("BOOK_DESC", current.getDescription());
            intent.putExtra("BOOK_NOTES", current.getNotes());
            intent.putExtra("BOOK_URL", current.getWebUrl());
            intent.putExtra("BOOK_IMAGE", current.getImageRes());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    @SuppressLint("NotifyDataSetChanged")
    public void setBooks(List<Book> books) {
        this.books = books;
        notifyDataSetChanged();
    }
}