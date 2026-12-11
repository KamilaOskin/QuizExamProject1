package com.quizapp.model;
public interface Scorable {
    int getPoints();
    boolean isCorrect(String answer);
}
