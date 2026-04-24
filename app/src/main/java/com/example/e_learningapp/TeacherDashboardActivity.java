package com.example.e_learningapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class TeacherDashboardActivity extends AppCompatActivity {

    CardView cardConductLive, cardUploadRecorded, cardUploadAssignments, cardCheckAssignments, cardCreateTests, cardEvaluateTests;
    TextView tvUserEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_dashboard);

        tvUserEmail = findViewById(R.id.tvUserEmail);
        String userEmail = getIntent().getStringExtra("USER_EMAIL");
        if (userEmail != null && !userEmail.isEmpty()) {
            tvUserEmail.setText(userEmail);
        }

        tvUserEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(TeacherDashboardActivity.this, ProfileActivity.class));
            }
        });

        cardConductLive = findViewById(R.id.cardConductLive);
        cardUploadRecorded = findViewById(R.id.cardUploadRecorded);
        cardUploadAssignments = findViewById(R.id.cardUploadAssignments);
        cardCheckAssignments = findViewById(R.id.cardCheckAssignments);
        cardCreateTests = findViewById(R.id.cardCreateTests);
        cardEvaluateTests = findViewById(R.id.cardEvaluateTests);

        cardConductLive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(TeacherDashboardActivity.this, TeacherConductLiveActivity.class));
            }
        });

        cardUploadRecorded.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(TeacherDashboardActivity.this, TeacherUploadLectureActivity.class));
            }
        });

        cardUploadAssignments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(TeacherDashboardActivity.this, TeacherUploadAssignmentActivity.class));
            }
        });

        cardCheckAssignments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(TeacherDashboardActivity.this, TeacherCheckAssignmentsActivity.class));
            }
        });

        cardCreateTests.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(TeacherDashboardActivity.this, TeacherCreateTestActivity.class));
            }
        });

        cardEvaluateTests.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(TeacherDashboardActivity.this, TeacherEvaluateTestsActivity.class));
            }
        });
    }
}
