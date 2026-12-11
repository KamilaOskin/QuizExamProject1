package com.quizapp.model;
import java.util.List;

public abstract class ChoiceQuestion extends Question {
    private final List<String> options;
    protected ChoiceQuestion(String id, String text, int points, List<String> options) {
        super(id, text, points);
        if (options == null || options.size() < 2) throw new IllegalArgumentException("At least two options are required");
        this.options = List.copyOf(options);
    }
    public List<String> getOptions() { return options; }
    @Override public String getOptionsLine() { return String.join("~", options); }
    protected boolean hasOption(String value) {
        return options.stream().anyMatch(o -> o.equalsIgnoreCase(value.trim()));
    }
}
