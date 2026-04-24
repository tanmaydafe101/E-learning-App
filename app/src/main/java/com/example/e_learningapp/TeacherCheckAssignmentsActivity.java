package com.example.e_learningapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.e_learningapp.adapters.AssignmentAdapter;
import com.example.e_learningapp.models.AssignmentModel;
import java.util.ArrayList;
import java.util.List;

public class TeacherCheckAssignmentsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_generic);

        TextView tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText("Student Submissions");

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<AssignmentModel> list = new ArrayList<>();
        list.add(new AssignmentModel("Build a Login Screen (Riddh)", "Submitted 2 hrs ago", "Needs Review"));
        list.add(new AssignmentModel("Calculator App (Sanket)", "Submitted yesterday", "Graded"));

        AssignmentAdapter adapter = new AssignmentAdapter(list);
        recyclerView.setAdapter(adapter);
    }
}
