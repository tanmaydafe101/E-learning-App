package com.example.e_learningapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.e_learningapp.adapters.NoteAdapter;
import com.example.e_learningapp.models.NoteModel;
import java.util.ArrayList;
import java.util.List;

public class StudentNotesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_generic);

        TextView tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText("Class Notes");

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<NoteModel> noteList = new ArrayList<>();
        noteList.add(new NoteModel("Unit 1 - Basics.pdf", "2.1 MB"));
        noteList.add(new NoteModel("Unit 2 - UI Design.pdf", "4.5 MB"));
        noteList.add(new NoteModel("Cheat Sheet.pdf", "1.1 MB"));

        NoteAdapter adapter = new NoteAdapter(noteList);
        recyclerView.setAdapter(adapter);
    }
}
