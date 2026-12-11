package com.quizapp.service;
import com.quizapp.model.QuizResult;
import java.util.*;
import java.util.stream.Collectors;
public class StatisticsService {
    public List<QuizResult> bestResults(List<QuizResult> results) {
        return results.stream().sorted(Comparator.comparingDouble(QuizResult::getPercentage).reversed()).limit(10).toList();
    }
    public double averagePercentage(List<QuizResult> results) {
        return results.stream().mapToDouble(QuizResult::getPercentage).average().orElse(0.0);
    }
    public Map<String, Long> attemptsByStudent(List<QuizResult> results) {
        return results.stream().collect(Collectors.groupingBy(QuizResult::getStudentName, Collectors.counting()));
    }
}
