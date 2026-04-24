package com.example.e_learningapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class StudentResultsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_generic_action);

        TextView tvTitleAction = findViewById(R.id.tvTitleAction);
        ImageView ivActionIcon = findViewById(R.id.ivActionIcon);
        TextView tvActionContent = findViewById(R.id.tvActionContent);
        Button btnAction = findViewById(R.id.btnAction);

        tvTitleAction.setText("My Results");
        ivActionIcon.setImageResource(android.R.drawable.ic_menu_sort_by_size);
        tvActionContent.setText("Overall Performance: 85%\n\nRank: 4th in Class\nAttendance: 92%");
        btnAction.setText("Download Report");

        btnAction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(StudentResultsActivity.this, "Downloading PDF...", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
