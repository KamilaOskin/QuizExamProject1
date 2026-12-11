package com.quizapp.model;
public class TrueFalseQuestion extends Question {
    private final boolean correct;
    public TrueFalseQuestion(String id, String text, int points, boolean correct) {
        super(id, text, points); this.correct = correct;
    }
    @Override public String getType() { return "TRUE_FALSE"; }
    @Override public String getOptionsLine() { return "True~False"; }
    @Override public String getCorrectAnswer() { return Boolean.toString(correct); }
    @Override public boolean isValidAnswer(String answer) {
        return answer != null && (answer.equalsIgnoreCase("true") || answer.equalsIgnoreCase("false"));
    }
    @Override public boolean isCorrect(String answer) { return isValidAnswer(answer) && Boolean.toString(correct).equalsIgnoreCase(answer.trim()); }
}
