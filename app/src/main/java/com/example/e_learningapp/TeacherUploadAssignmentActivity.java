package com.example.e_learningapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TeacherUploadAssignmentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_generic_form);

        TextView tvFormTitle = findViewById(R.id.tvFormTitle);
        EditText etTitle = findViewById(R.id.etField1);
        EditText etDeadline = findViewById(R.id.etField2);
        EditText etDesc = findViewById(R.id.etField3);
        Button btnSubmit = findViewById(R.id.btnSubmitForm);

        tvFormTitle.setText("Create Assignment");
        etTitle.setHint("Assignment Title");
        etDeadline.setHint("Deadline Date");
        etDesc.setHint("Instructions");
        btnSubmit.setText("Upload Assignment");

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TeacherUploadAssignmentActivity.this, "Assignment Created!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
