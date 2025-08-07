package com.mohan.quiz;

import java.util.List;

public class Quiz {
    private List<Question> questions;
    private int score;

    public Quiz(List<Question> questions) {
        this.questions = questions;
        this.score = 0;
    }

    public void incrementScore() {
        score++;
    }

    public int getScore() {
        return score;
    }
}
