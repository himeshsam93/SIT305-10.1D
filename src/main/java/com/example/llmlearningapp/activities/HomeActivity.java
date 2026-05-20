package com.example.llmlearningapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.example.llmlearningapp.R;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        LinearLayout taskCard = findViewById(R.id.taskCard);

        Button profileBtn = findViewById(R.id.profileBtn);
        Button historyBtn = findViewById(R.id.historyBtn);
        Button upgradeBtn = findViewById(R.id.upgradeBtn);

        taskCard.setOnClickListener(v ->
                startActivity(new Intent(
                        this,
                        TaskActivity.class)));

        profileBtn.setOnClickListener(v ->
                startActivity(new Intent(
                        this,
                        ProfileActivity.class)));

        historyBtn.setOnClickListener(v ->
                startActivity(new Intent(
                        this,
                        HistoryActivity.class)));

        upgradeBtn.setOnClickListener(v ->
                startActivity(new Intent(
                        this,
                        UpgradeActivity.class)));
    }
}
