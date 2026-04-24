package com.example.e_learningapp.models;

public class TestModel {
    private String title;
    private String totalMarks;
    private String duration;

    public TestModel(String title, String totalMarks, String duration) {
        this.title = title;
        this.totalMarks = totalMarks;
        this.duration = duration;
    }

    public String getTitle() { return title; }
    public String getTotalMarks() { return totalMarks; }
    public String getDuration() { return duration; }
}
