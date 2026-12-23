package com.example.mob1_final_project_deema_al_maqadma_23230766.data.local;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "books_table")
public class Book {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private final String title;
    private final String author;
    private final String category;
    private final String description;
    private String notes;
    private final String webUrl;
    private final int imageRes; // نوع int ليقبل R.drawable...

    public Book(String title, String author, String category, String description, String notes, String webUrl, int imageRes) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.description = description;
        this.notes = notes;
        this.webUrl = webUrl;
        this.imageRes = imageRes;
    }

    public void setId(int id) { this.id = id; }
    public int getId() { return id; }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public String getWebUrl() { return webUrl; }
    public int getImageRes() { return imageRes; }
}