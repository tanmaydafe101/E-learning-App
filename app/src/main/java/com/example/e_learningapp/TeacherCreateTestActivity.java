package com.example.e_learningapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TeacherCreateTestActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_generic_form);

        TextView tvFormTitle = findViewById(R.id.tvFormTitle);
        EditText etTitle = findViewById(R.id.etField1);
        EditText etMarks = findViewById(R.id.etField2);
        EditText etDuration = findViewById(R.id.etField3);
        Button btnSubmit = findViewById(R.id.btnSubmitForm);

        tvFormTitle.setText("Create Mock Test");
        etTitle.setHint("Test Title");
        etMarks.setHint("Total Marks");
        etDuration.setHint("Duration (e.g. 60 mins)");
        btnSubmit.setText("Publish Test");

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TeacherCreateTestActivity.this, "Test Published!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
