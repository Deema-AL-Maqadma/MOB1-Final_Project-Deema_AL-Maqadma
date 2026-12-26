package com.example.mob1_final_project_deema_al_maqadma_23230766.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mob1_final_project_deema_al_maqadma_23230766.R;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.entity.BookEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * محول RecyclerView لعرض كتب LexiconShelf في نمطي Linear و Grid.
 */
public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    public interface OnBookClickListener {
        void onBookClick(BookEntity book);
    }

    private final List<BookEntity> books = new ArrayList<>();
    private final OnBookClickListener clickListener;
    private boolean isGridMode = false;

    public BookAdapter(OnBookClickListener clickListener) {
        this.clickListener = clickListener;
    }

    // تحديث قائمة الكتب عند تغير LiveData من Room
    @SuppressLint("NotifyDataSetChanged")
    public void setBooks(List<BookEntity> newBooks) {
        books.clear();
        if (newBooks != null) {
            books.addAll(newBooks);
        }
        notifyDataSetChanged();
    }

    // ضبط شكل البطاقة بحسب نمط العرض المحفوظ
    @SuppressLint("NotifyDataSetChanged")
    public void setGridMode(boolean gridMode) {
        this.isGridMode = gridMode;
        notifyDataSetChanged();
    }

    public BookEntity getBookAt(int position) {
        return books.get(position);
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        BookEntity book = books.get(position);
        holder.bind(book, isGridMode, clickListener);
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {

        private final ImageView ivBookCover;
        private final TextView tvBookTitle;
        private final TextView tvBookAuthor;
        private final TextView tvBookCategory;
        private final TextView tvReadingStatus;
        private final TextView tvBookRating;

        BookViewHolder(@NonNull View itemView) {
            super(itemView);
            ivBookCover = itemView.findViewById(R.id.ivBookCover);
            tvBookTitle = itemView.findViewById(R.id.tvBookTitle);
            tvBookAuthor = itemView.findViewById(R.id.tvBookAuthor);
            tvBookCategory = itemView.findViewById(R.id.tvBookCategory);
            tvReadingStatus = itemView.findViewById(R.id.tvReadingStatus);
            tvBookRating = itemView.findViewById(R.id.tvBookRating);
        }

        @SuppressLint("SetTextI18n")
        void bind(BookEntity book, boolean isGridMode, OnBookClickListener listener) {
            tvBookTitle.setText(book.getTitle());
            tvBookAuthor.setText(book.getAuthor());
            tvBookCategory.setText(book.getCategory());
            tvReadingStatus.setText("• " + book.getReadingStatus());
            tvBookRating.setText(String.format(Locale.US, "★ %.1f", book.getRating()));

            int coverRes = book.getCoverResId() != 0 ? book.getCoverResId() : R.drawable.ic_book_placeholder;
            ivBookCover.setImageResource(coverRes);

            // في وضع Grid نُخفي حالة القراءة المختصرة لتقليل الازدحام البصري
            tvReadingStatus.setVisibility(isGridMode ? View.GONE : View.VISIBLE);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onBookClick(book);
                }
            });
        }
    }
}