package com.example.e_learningapp.models;

public class VideoModel {
    private String title;
    private String duration;
    private String instructor;

    public VideoModel(String title, String duration, String instructor) {
        this.title = title;
        this.duration = duration;
        this.instructor = instructor;
    }

    public String getTitle() { return title; }
    public String getDuration() { return duration; }
    public String getInstructor() { return instructor; }
}
