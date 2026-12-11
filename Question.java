package com.quizapp.model;

public abstract class Question implements Scorable, Validatable, Comparable<Question> {
    private final String id;
    private final String text;
    private final int points;

    protected Question(String id, String text, int points) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Question id is required");
        if (text == null || text.isBlank()) throw new IllegalArgumentException("Question text is required");
        if (points < 1) throw new IllegalArgumentException("Points must be positive");
        this.id = id.trim();
        this.text = text.trim();
        this.points = points;
    }
    public String getId() { return id; }
    public String getText() { return text; }
    @Override public int getPoints() { return points; }
    public abstract String getType();
    public abstract String getOptionsLine();
    public abstract String getCorrectAnswer();
    @Override public int compareTo(Question other) { return this.text.compareToIgnoreCase(other.text); }
    @Override public String toString() { return "[" + id + "] " + text; }
}
