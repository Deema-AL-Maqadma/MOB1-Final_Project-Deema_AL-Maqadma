package com.example.mob1_final_project_deema_al_maqadma_23230766.data.local;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * يمثل جدول الكتب في قاعدة بيانات Room.
 * يحتوي على جميع الحقول المطلوبة (غلاف، عنوان، مؤلف، قسم، تقييم، رابط، ملاحظات).
 */
@Entity(tableName = "books_table")
public class Book {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private final String title;          // عنوان الكتاب
    private final String author;         // اسم المؤلف
    private final String category;       // التخصص (Technology, Medicine, Psychology, Philosophy, Faith, Literature)
    private final String description;    // نبذة عن الكتاب
    private String personalNotes;  // ملاحظات واقتباسات شخصية (قابلة للتعديل)
    private final String webUrl;         // رابط خارجي للكتاب (للـ Implicit Intent)
    private final String imageUri;       // رابط أو اسم صورة الغلاف
    private final float rating;          // تقييم الكتاب (مثلاً 4.8)
    private String readingStatus;  // حالة القراءة: Reading, Completed, To Read

    public Book(String title, String author, String category, String description,
                String personalNotes, String webUrl, String imageUri, float rating, String readingStatus) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.description = description;
        this.personalNotes = personalNotes;
        this.webUrl = webUrl;
        this.imageUri = imageUri;
        this.rating = rating;
        this.readingStatus = readingStatus;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getPersonalNotes() { return personalNotes; }
    public void setPersonalNotes(String personalNotes) { this.personalNotes = personalNotes; }

    public String getWebUrl() { return webUrl; }
    public String getImageUri() { return imageUri; }
    public float getRating() { return rating; }
    public String getReadingStatus() { return readingStatus; }
    public void setReadingStatus(String readingStatus) { this.readingStatus = readingStatus; }
}
