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
 * واجهة الوصول للبيانات (DAO) مع دعم الحذف الناعم واسترجاع الكتب.
 */
@Dao
public interface BookDao {

    @Insert
    void insertBook(BookEntity book);

    @Update
    void updateBook(BookEntity book);

    // حذف نهائي من قاعدة البيانات (يُستخدم من سلة المحذوفات)
    @Delete
    void deleteBookPermanently(BookEntity book);

    // الكتب النشطة فقط في الشاشة الرئيسية
    @Query("SELECT * FROM books_table WHERE isDeleted = 0 ORDER BY title ASC")
    LiveData<List<BookEntity>> getAllBooks();

    // الكتب الموجودة في سلة المحذوفات
    @Query("SELECT * FROM books_table WHERE isDeleted = 1 ORDER BY title ASC")
    LiveData<List<BookEntity>> getDeletedBooks();

    @Query("SELECT * FROM books_table WHERE id = :bookId LIMIT 1")
    LiveData<BookEntity> getBookById(int bookId);

    // نقل كتاب إلى سلة المحذوفات (Soft Delete)
    @Query("UPDATE books_table SET isDeleted = 1 WHERE id = :bookId")
    void softDeleteBook(int bookId);

    // استرجاع كتاب من سلة المحذوفات (Restore)
    @Query("UPDATE books_table SET isDeleted = 0 WHERE id = :bookId")
    void restoreBook(int bookId);
}