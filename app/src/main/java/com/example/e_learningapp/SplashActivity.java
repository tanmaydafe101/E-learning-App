package com.example.e_learningapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;

import android.os.Handler;
import com.example.e_learningapp.utils.SessionManager;
import com.example.e_learningapp.models.User;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Delay for 2 seconds then open appropriate page
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                SessionManager sessionManager = new SessionManager(SplashActivity.this);
                if (sessionManager.isLoggedIn()) {
                    User user = sessionManager.getUserDetails();
                    
                    // Fixed: Added null checking for user to prevent NullPointerException
                    if (user != null) {
                        Intent intent;
                        if ("Teacher".equals(user.getRole())) {
                            intent = new Intent(SplashActivity.this, TeacherDashboardActivity.class);
                        } else {
                            intent = new Intent(SplashActivity.this, StudentDashboardActivity.class);
                        }
                        startActivity(intent);
                    } else {
                        // User session exists but data is corrupted/missing. Log out and go to role selection.
                        sessionManager.logoutUser();
                        Intent intent = new Intent(SplashActivity.this, RoleSelectionActivity.class);
                        startActivity(intent);
                    }
                } else {
                    Intent intent = new Intent(SplashActivity.this, RoleSelectionActivity.class);
                    startActivity(intent);
                }
                finish();
            }
        }, 2000);
    }
}