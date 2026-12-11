package com.quizapp.model;
import java.util.*;
public class MultiChoiceQuestion extends ChoiceQuestion {
    private final Set<String> correctOptions;
    public MultiChoiceQuestion(String id, String text, int points, List<String> options, Set<String> correctOptions) {
        super(id, text, points, options);
        if (correctOptions == null || correctOptions.isEmpty() || !options.containsAll(correctOptions))
            throw new IllegalArgumentException("Correct options must be selected from available options");
        this.correctOptions = Set.copyOf(correctOptions);
    }
    @Override public String getType() { return "MULTI"; }
    @Override public String getCorrectAnswer() { return String.join("~", correctOptions); }
    @Override public boolean isValidAnswer(String answer) {
        if (answer == null || answer.isBlank()) return false;
        Set<String> given = new HashSet<>(Arrays.asList(answer.split(",")));
        return !given.isEmpty() && given.stream().allMatch(this::hasOption);
    }
    @Override public boolean isCorrect(String answer) {
        if (!isValidAnswer(answer)) return false;
        Set<String> given = new HashSet<>();
        for (String part : answer.split(",")) given.add(part.trim().toLowerCase());
        Set<String> expected = new HashSet<>();
        for (String part : correctOptions) expected.add(part.toLowerCase());
        return given.equals(expected);
    }
    @Override public String getOptionsLine() { return super.getOptionsLine(); }
}
