package com.example.llmlearningapp.activities;

public class HistoryItem {

    String question;
    String answer;

    public HistoryItem(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }
}
