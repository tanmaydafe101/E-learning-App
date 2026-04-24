package com.example.e_learningapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TeacherUploadLectureActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_generic_form);

        TextView tvFormTitle = findViewById(R.id.tvFormTitle);
        EditText etTitle = findViewById(R.id.etField1);
        EditText etDuration = findViewById(R.id.etField2);
        EditText etLink = findViewById(R.id.etField3);
        Button btnSubmit = findViewById(R.id.btnSubmitForm);

        tvFormTitle.setText("Upload Recorded Video");
        etTitle.setHint("Video Title");
        etDuration.setHint("Duration (e.g. 45 mins)");
        etLink.setHint("Video File path or URL");
        btnSubmit.setText("Upload Video");

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TeacherUploadLectureActivity.this, "Video Uploaded Successfully!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
