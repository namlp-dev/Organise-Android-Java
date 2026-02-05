package com.example.organise.model;

public class Task {
    private int id;
    private String title;
    private String description;
    private String date; // Lưu dưới dạng String (dd-MM-yyyy) cho đơn giản

    // Constructor rỗng
    public Task() {
    }

    // Constructor đầy đủ (dùng khi lấy từ DB)
    public Task(int id, String title, String description, String date) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.date = date;
    }

    // Constructor không ID (dùng khi tạo mới)
    public Task(String title, String description, String date) {
        this.title = title;
        this.description = description;
        this.date = date;
    }

    // Getters và Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}