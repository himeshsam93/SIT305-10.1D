package com.example.llmlearningapp.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.llmlearningapp.R;

public class UpgradeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upgrade);

        ImageButton backBtn = findViewById(R.id.backBtn);

        Button starterBtn = findViewById(R.id.starterBtn);
        Button intermediateBtn = findViewById(R.id.intermediateBtn);
        Button advancedBtn = findViewById(R.id.advancedBtn);

        backBtn.setOnClickListener(v -> finish());

        starterBtn.setOnClickListener(v ->
                Toast.makeText(this,
                        "Starter Plan Purchased",
                        Toast.LENGTH_SHORT).show());

        intermediateBtn.setOnClickListener(v ->
                Toast.makeText(this,
                        "Intermediate Plan Purchased",
                        Toast.LENGTH_SHORT).show());

        advancedBtn.setOnClickListener(v ->
                Toast.makeText(this,
                        "Advanced Plan Purchased",
                        Toast.LENGTH_SHORT).show());
    }
}
