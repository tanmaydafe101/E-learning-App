package com.example.e_learningapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.e_learningapp.adapters.VideoAdapter;
import com.example.e_learningapp.models.VideoModel;
import java.util.ArrayList;
import java.util.List;

public class StudentRecordedActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_generic);

        TextView tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText("Recorded Lectures");

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<VideoModel> videoList = new ArrayList<>();
        videoList.add(new VideoModel("Introduction to Android", "45 mins", "Dr. Smith"));
        videoList.add(new VideoModel("Activities and Lifecycles", "50 mins", "Prof. Johnson"));
        videoList.add(new VideoModel("RecyclerView in Depth", "60 mins", "Dr. Smith"));
        videoList.add(new VideoModel("Material Design Basics", "40 mins", "Alan Turing"));

        VideoAdapter adapter = new VideoAdapter(videoList);
        recyclerView.setAdapter(adapter);
    }
}
