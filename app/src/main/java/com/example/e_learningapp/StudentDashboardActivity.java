package com.example.e_learningapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class StudentDashboardActivity extends AppCompatActivity {

    CardView cardLiveLectures, cardRecorded, cardNotes, cardAssignments, cardTests, cardResults;
    TextView tvUserEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        tvUserEmail = findViewById(R.id.tvUserEmail);
        String userEmail = getIntent().getStringExtra("USER_EMAIL");
        if (userEmail != null && !userEmail.isEmpty()) {
            tvUserEmail.setText(userEmail);
        }

        tvUserEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(StudentDashboardActivity.this, ProfileActivity.class));
            }
        });

        cardLiveLectures = findViewById(R.id.cardLiveLectures);
        cardRecorded = findViewById(R.id.cardRecorded);
        cardNotes = findViewById(R.id.cardNotes);
        cardAssignments = findViewById(R.id.cardAssignments);
        cardTests = findViewById(R.id.cardTests);
        cardResults = findViewById(R.id.cardResults);

        cardLiveLectures.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(StudentDashboardActivity.this, StudentLiveActivity.class));
            }
        });

        cardRecorded.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(StudentDashboardActivity.this, StudentRecordedActivity.class));
            }
        });

        cardNotes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(StudentDashboardActivity.this, StudentNotesActivity.class));
            }
        });

        cardAssignments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(StudentDashboardActivity.this, StudentAssignmentsActivity.class));
            }
        });

        cardTests.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(StudentDashboardActivity.this, StudentTestsActivity.class));
            }
        });

        cardResults.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(StudentDashboardActivity.this, StudentResultsActivity.class));
            }
        });
    }
}
