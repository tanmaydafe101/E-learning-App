package com.example.e_learningapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class StudentLiveActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_generic_action);

        TextView tvTitleAction = findViewById(R.id.tvTitleAction);
        ImageView ivActionIcon = findViewById(R.id.ivActionIcon);
        TextView tvActionContent = findViewById(R.id.tvActionContent);
        Button btnAction = findViewById(R.id.btnAction);

        tvTitleAction.setText("Live Lectures");
        ivActionIcon.setImageResource(android.R.drawable.presence_video_online);
        tvActionContent.setText("Currently no live lecture is scheduled.");
        btnAction.setText("Refresh");

        btnAction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(StudentLiveActivity.this, "Refreshing feed...", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
