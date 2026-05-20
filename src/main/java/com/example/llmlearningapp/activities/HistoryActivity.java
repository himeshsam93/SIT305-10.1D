package com.example.llmlearningapp.activities;

import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.llmlearningapp.activities.HistoryAdapter;
import com.example.llmlearningapp.activities.HistoryItem;
import com.example.llmlearningapp.R;

import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        ImageButton backBtn = findViewById(R.id.backBtn);

        backBtn.setOnClickListener(v -> finish());

        recyclerView = findViewById(R.id.historyRecycler);

        ArrayList<HistoryItem> list = new ArrayList<>();

        list.add(new HistoryItem(
                "What is AI?",
                "Artificial Intelligence simulates human intelligence."
        ));

        list.add(new HistoryItem(
                "What is Machine Learning?",
                "Machine Learning allows systems to learn from data."
        ));

        HistoryAdapter adapter = new HistoryAdapter(list);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerView.setAdapter(adapter);
    }
}