package com.example.mob1_final_project_deema_al_maqadma_23230766.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * كيان الكتاب (Room Entity) يمثل جدول الكتب داخل قاعدة البيانات المحلية.
 */
@Entity(tableName = "books_table")
public class BookEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String title;          // عنوان الكتاب
    private String author;         // اسم المؤلف
    private String category;       // التصنيف (Technology, Medicine, Psychology, Philosophy, Faith, Literature)
    private String description;    // ملخص الكتاب
    private String personalNotes;  // ملاحظات المستخدم الشخصية
    private String readingStatus;  // حالة القراءة (To Read, Reading, Completed)
    private float rating;          // التقييم من 5
    private String resourceUrl;    // رابط المرجع للـ Implicit Intent
    private int coverResId;        // معرف صورة الغلاف في drawable
    private boolean isDeleted; // false = في المكتبة، true = في سلة المحذوفات

    public BookEntity(String title,
                      String author,
                      String category,
                      String description,
                      String personalNotes,
                      String readingStatus,
                      float rating,
                      String resourceUrl,
                      int coverResId) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.description = description;
        this.personalNotes = personalNotes;
        this.readingStatus = readingStatus;
        this.rating = rating;
        this.resourceUrl = resourceUrl;
        this.coverResId = coverResId;
        this.isDeleted = false;
    }

    // --- Getters & Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPersonalNotes() { return personalNotes; }
    public void setPersonalNotes(String personalNotes) { this.personalNotes = personalNotes; }

    public String getReadingStatus() { return readingStatus; }
    public void setReadingStatus(String readingStatus) { this.readingStatus = readingStatus; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public String getResourceUrl() { return resourceUrl; }
    public void setResourceUrl(String resourceUrl) { this.resourceUrl = resourceUrl; }

    public int getCoverResId() { return coverResId; }
    public void setCoverResId(int coverResId) { this.coverResId = coverResId; }

    public boolean isDeleted() { return isDeleted; }
    public void setDeleted(boolean deleted) { isDeleted = deleted; }
}