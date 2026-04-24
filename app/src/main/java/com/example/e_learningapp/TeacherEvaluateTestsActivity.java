package com.example.e_learningapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.e_learningapp.adapters.TestAdapter;
import com.example.e_learningapp.models.TestModel;
import java.util.ArrayList;
import java.util.List;

public class TeacherEvaluateTestsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_generic);

        TextView tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText("Tests to Evaluate");

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<TestModel> list = new ArrayList<>();
        list.add(new TestModel("Midterm Exam - Auto Graded", "50", "View Scores"));
        list.add(new TestModel("Quiz 1 - Manual Review", "10", "Pending: 5"));

        TestAdapter adapter = new TestAdapter(list);
        recyclerView.setAdapter(adapter);
    }
}
