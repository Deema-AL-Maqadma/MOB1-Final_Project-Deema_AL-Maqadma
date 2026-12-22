package com.example.mob1_final_project_deema_al_maqadma_23230766.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

/**
 * Data Access Object: يحدد عمليات الـ CRUD الأربعة لقاعدة البيانات.
 */
@Dao
public interface BookDao {

    @Insert
    void insert(Book book);

    @Update
    void update(Book book);

    @Delete
    void delete(Book book);

    // استعلام لجلب جميع الكتب مرتبة أبجدياً؛ يعيد LiveData لتحديث الواجهة تلقائياً
    @Query("SELECT * FROM books_table ORDER BY title ASC")
    LiveData<List<Book>> getAllBooks();

    // البحث بالاسم أو اسم المؤلف (ميزة البحث المتقدمة للبونص)
    @Query("SELECT * FROM books_table WHERE title LIKE '%' || :query || '%' OR author LIKE '%' || :query || '%'")
    LiveData<List<Book>> searchBooks(String query);

    // الفلترة حسب التخصص المختار
    @Query("SELECT * FROM books_table WHERE category = :category")
    LiveData<List<Book>> getBooksByCategory(String category);
}
