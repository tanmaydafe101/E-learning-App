package com.example.e_learningapp.models;

public class AssignmentModel {
    private String title;
    private String deadline;
    private String status; // "Pending", "Submitted", "Graded"

    public AssignmentModel(String title, String deadline, String status) {
        this.title = title;
        this.deadline = deadline;
        this.status = status;
    }

    public String getTitle() { return title; }
    public String getDeadline() { return deadline; }
    public String getStatus() { return status; }
}
