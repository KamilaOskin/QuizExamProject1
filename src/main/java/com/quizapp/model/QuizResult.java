package com.quizapp.model;
import java.time.LocalDateTime;
public class QuizResult {
    private final String studentName;
    private final String quizTitle;
    private final int score;
    private final int maxScore;
    private final LocalDateTime completedAt;
    public QuizResult(String studentName, String quizTitle, int score, int maxScore) {
        this.studentName = studentName; this.quizTitle = quizTitle; this.score = score;
        this.maxScore = maxScore; this.completedAt = LocalDateTime.now();
    }
    public String getStudentName() { return studentName; }
    public String getQuizTitle() { return quizTitle; }
    public int getScore() { return score; }
    public int getMaxScore() { return maxScore; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public double getPercentage() { return maxScore == 0 ? 0 : score * 100.0 / maxScore; }
    public String toCsv() { return studentName.replace(","," ") + "," + quizTitle.replace(","," ") + "," + score + "," + maxScore + "," + completedAt; }
}
