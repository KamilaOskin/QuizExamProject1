package com.quizapp.service;
import com.quizapp.model.*;
import java.util.*;
import java.util.function.Predicate;

public class QuizService {
    public QuizResult conduct(Quiz quiz, String studentName, Scanner scanner) {
        int score=0; long start=System.nanoTime();
        System.out.println("\nStarting: " + quiz.getTitle() + " (" + quiz.getTimeLimitSeconds() + " sec)");
        for (int i=0; i<quiz.getQuestions().size(); i++) {
            long elapsed=(System.nanoTime()-start)/1_000_000_000L;
            if (elapsed >= quiz.getTimeLimitSeconds()) { System.out.println("Time is up"); break; }
            Question q=quiz.getQuestions().get(i);
            System.out.println("\n"+(i+1)+". "+q.getText()+" ["+q.getPoints()+" point(s)]");
            if (q instanceof ChoiceQuestion choice) {
                for (String option : choice.getOptions()) System.out.println(" - "+option);
            } else System.out.println(" - True / False");
            System.out.print("Your answer: ");
            String answer=scanner.nextLine().trim();
            try {
                validate(q,answer);
                if (q.isCorrect(answer)) { score+=q.getPoints(); System.out.println("Correct"); }
                else System.out.println("Not correct. Correct answer: "+q.getCorrectAnswer());
            } catch (InvalidAnswerException ex) { System.out.println(ex.getMessage()+" Correct answer: "+q.getCorrectAnswer()); }
        }
        return new QuizResult(studentName,quiz.getTitle(),score,quiz.getMaxScore());
    }
    public void validate(Question q, String answer) throws InvalidAnswerException {
        if (!q.isValidAnswer(answer)) throw new InvalidAnswerException("Invalid answer format. Please use one of the shown options.");
    }
    public List<Question> search(List<Question> questions, String keyword) {
        String key=keyword.toLowerCase();
        return questions.stream().filter(q -> q.getText().toLowerCase().contains(key)).toList();
    }
    public List<Question> sortedByPoints(List<Question> questions) {
        return questions.stream().sorted(Comparator.comparingInt(Question::getPoints).reversed()).toList();
    }
    public Map<String, Long> countByType(List<Question> questions) {
        return questions.stream().collect(java.util.stream.Collectors.groupingBy(Question::getType, java.util.stream.Collectors.counting()));
    }
}
