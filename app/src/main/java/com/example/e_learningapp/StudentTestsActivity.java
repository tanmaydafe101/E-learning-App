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

public class StudentTestsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_generic);

        TextView tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText("Available Tests");

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<TestModel> list = new ArrayList<>();
        list.add(new TestModel("Midterm Exam", "50", "60 mins"));
        list.add(new TestModel("Quiz 1", "10", "15 mins"));
        list.add(new TestModel("Quiz 2", "15", "20 mins"));

        TestAdapter adapter = new TestAdapter(list);
        recyclerView.setAdapter(adapter);
    }
}
