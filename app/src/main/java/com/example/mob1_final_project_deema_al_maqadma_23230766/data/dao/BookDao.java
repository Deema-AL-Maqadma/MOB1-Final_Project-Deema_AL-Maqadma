package com.example.mob1_final_project_deema_al_maqadma_23230766.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.mob1_final_project_deema_al_maqadma_23230766.data.entity.BookEntity;

import java.util.List;

/**
 * واجهة الوصول للبيانات (DAO) لتنفيذ عمليات CRUD على جدول الكتب.
 */
@Dao
public interface BookDao {

    @Insert
    void insertBook(BookEntity book);

    @Update
    void updateBook(BookEntity book);

    @Delete
    void deleteBook(BookEntity book);

    // جلب جميع الكتب مرتبة أبجدياً مع تحديث تلقائي للواجهة عبر LiveData
    @Query("SELECT * FROM books_table ORDER BY title ASC")
    LiveData<List<BookEntity>> getAllBooks();

    // جلب كتاب واحد حسب الـ ID لشاشة التفاصيل
    @Query("SELECT * FROM books_table WHERE id = :bookId LIMIT 1")
    LiveData<BookEntity> getBookById(int bookId);
}