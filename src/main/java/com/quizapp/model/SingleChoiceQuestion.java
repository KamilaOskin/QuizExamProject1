package com.quizapp.model;
import java.util.List;
public class SingleChoiceQuestion extends ChoiceQuestion {
    private final String correctOption;
    public SingleChoiceQuestion(String id, String text, int points, List<String> options, String correctOption) {
        super(id, text, points, options);
        if (correctOption == null || !hasOption(correctOption)) throw new IllegalArgumentException("Correct option must exist in options");
        this.correctOption = correctOption.trim();
    }
    @Override public String getType() { return "SINGLE"; }
    @Override public String getCorrectAnswer() { return correctOption; }
    @Override public boolean isValidAnswer(String answer) { return answer != null && hasOption(answer); }
    @Override public boolean isCorrect(String answer) { return isValidAnswer(answer) && correctOption.equalsIgnoreCase(answer.trim()); }
}
