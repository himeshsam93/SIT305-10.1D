package com.example.llmlearningapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

import com.example.llmlearningapp.R;

public class ProfileActivity extends AppCompatActivity {

    ImageButton backBtn;
    Button shareBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        backBtn = findViewById(R.id.backBtn);
        shareBtn = findViewById(R.id.shareBtn);

        backBtn.setOnClickListener(v -> finish());

        shareBtn.setOnClickListener(v -> {

            String shareText =
                    "My AI Learning Assistant Stats\n\n" +
                            "Questions Answered: 10\n" +
                            "Correct Answers: 8\n" +
                            "Incorrect Answers: 2\n\n" +
                            "Powered by LLM Learning App";

            Intent intent = new Intent(Intent.ACTION_SEND);

            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, shareText);

            startActivity(Intent.createChooser(
                    intent,
                    "Share using"
            ));
        });
    }
}
