package com.example.mob1_final_project_deema_al_maqadma_23230766.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.bookvault.R;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.local.Book;
import java.util.ArrayList;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    private final Context context;
    private List<Book> books = new ArrayList<>();
    private final OnBookClickListener listener;
    private boolean isGridMode = false;

    public interface OnBookClickListener {
        void onBookClick(Book book);
    }

    public BookAdapter(Context context, OnBookClickListener listener) {
        this.context = context;
        this.listener = listener;
    }

    public void setGridMode(boolean gridMode) {
        this.isGridMode = gridMode;
        notifyDataSetChanged();
    }

    public void setBooks(List<Book> books) {
        this.books = books;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // استخدام تصميم الشبكة إذا كان الـ Grid مفعلاً، وتصميم القائمة إذا كان خطياً
        int layoutId = isGridMode ? R.layout.item_book_grid : R.layout.item_book_linear;
        View view = LayoutInflater.from(context).inflate(layoutId, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book current = books.get(position);
        holder.tvTitle.setText(current.getTitle());
        holder.tvAuthor.setText(current.getAuthor());
        holder.tvCategory.setText(current.getCategory());

        if (holder.tvRating != null) {
            holder.tvRating.setText(String.valueOf(current.getRating()));
        }

        holder.itemView.setOnClickListener(v -> listener.onBookClick(current));
    }

    @Override
    public int getItemCount() { return books.size(); }

    public static class BookViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvAuthor, tvCategory, tvRating;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvBookTitle);
            tvAuthor = itemView.findViewById(R.id.tvBookAuthor);
            tvCategory = itemView.findViewById(R.id.tvBookCategory);
            tvRating = itemView.findViewById(R.id.tvBookRating);
        }
    }
}
