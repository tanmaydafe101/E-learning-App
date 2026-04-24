package com.example.e_learningapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TeacherConductLiveActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_generic_form);

        TextView tvFormTitle = findViewById(R.id.tvFormTitle);
        EditText etTitle = findViewById(R.id.etField1);
        EditText etTopic = findViewById(R.id.etField2);
        EditText etDescription = findViewById(R.id.etField3);
        Button btnSubmit = findViewById(R.id.btnSubmitForm);

        tvFormTitle.setText("Conduct Live Session");
        etTitle.setHint("Session Title");
        etTopic.setHint("Topic");
        etDescription.setHint("Description or Link");
        btnSubmit.setText("Start Live Stream");

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TeacherConductLiveActivity.this, "Live Session Started!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
