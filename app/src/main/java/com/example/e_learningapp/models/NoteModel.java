package com.example.e_learningapp.models;

public class NoteModel {
    private String title;
    private String size;

    public NoteModel(String title, String size) {
        this.title = title;
        this.size = size;
    }

    public String getTitle() { return title; }
    public String getSize() { return size; }
}
