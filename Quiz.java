package com.quizapp.model;
import java.util.*;
public class Quiz {
    private final String title;
    private final List<Question> questions;
    private final int timeLimitSeconds;
    public Quiz(String title, List<Question> questions, int timeLimitSeconds) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Quiz title is required");
        if (questions == null || questions.isEmpty()) throw new IllegalArgumentException("Quiz needs questions");
        if (timeLimitSeconds < 10) throw new IllegalArgumentException("Time limit must be at least 10 seconds");
        this.title = title; this.questions = new ArrayList<>(questions); this.timeLimitSeconds = timeLimitSeconds;
    }
    public String getTitle() { return title; }
    public List<Question> getQuestions() { return Collections.unmodifiableList(questions); }
    public int getTimeLimitSeconds() { return timeLimitSeconds; }
    public int getMaxScore() { return questions.stream().mapToInt(Question::getPoints).sum(); }
}
