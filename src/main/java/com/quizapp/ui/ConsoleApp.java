package com.quizapp.ui;
import com.quizapp.model.*;
import com.quizapp.repository.*;
import com.quizapp.service.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class ConsoleApp {
    private final Scanner scanner = new Scanner(System.in);
    private final Repository<Question> questionRepository =
        new FileQuestionRepository(Path.of("data","questions.txt"));
    private final QuizService quizService = new QuizService();
    private final StatisticsService statisticsService = new StatisticsService();
    private final Path resultsFile = Path.of("data","results.csv");

    public static void main(String[] args) { new ConsoleApp().run(); }
    public void run() {
        boolean running=true;
        while(running) {
            System.out.println("\n===== QUIZ / EXAM APPLICATION =====");
            System.out.println("1. Start quiz\n2. Search questions\n3. View question bank\n4. View statistics\n0. Exit");
            System.out.print("Choose: ");
            String choice=scanner.nextLine().trim();
            try {
                switch(choice) {
                    case "1" -> startQuiz();
                    case "2" -> searchQuestions();
                    case "3" -> showQuestions();
                    case "4" -> showStatistics();
                    case "0" -> { running=false; System.out.println("Goodbye"); }
                    default -> System.out.println("Please choose 0, 1, 2, 3 or 4");
                }
            } catch (DataAccessException ex) { System.out.println("Storage error: "+ex.getMessage()); }
            catch (RuntimeException ex) { System.out.println("Operation failed safely: "+ex.getMessage()); }
        }
    }
    private void startQuiz() {
        List<Question> questions=questionRepository.findAll();
        if(questions.isEmpty()) { System.out.println("No questions available"); return; }
        System.out.print("Student name: "); String name=scanner.nextLine().trim();
        if(name.isBlank()) { System.out.println("Name cannot be empty"); return; }
        Quiz quiz=new Quiz("Java OOP Basics",questions,300);
        QuizResult result=quizService.conduct(quiz,name,scanner);
        System.out.printf("%nResult: %d / %d (%.1f%%)%n",result.getScore(),result.getMaxScore(),result.getPercentage());
        saveResult(result);
    }
    private void searchQuestions() {
        System.out.print("Keyword: "); String key=scanner.nextLine();
        List<Question> found=quizService.search(questionRepository.findAll(),key);
        if(found.isEmpty()) System.out.println("Nothing found");
        else found.forEach(System.out::println);
    }
    private void showQuestions() {
        List<Question> questions=questionRepository.findAll();
        questions.stream().sorted().forEach(q -> System.out.println(q+" | "+q.getType()+" | "+q.getPoints()+" point(s)"));
        System.out.println("Question types: "+quizService.countByType(questions));
    }
    private void showStatistics() {
        List<QuizResult> results=loadResults();
        if(results.isEmpty()) { System.out.println("No results yet. Complete a quiz first."); return; }
        System.out.printf("Average score: %.1f%%%n",statisticsService.averagePercentage(results));
        System.out.println("Attempts by student: "+statisticsService.attemptsByStudent(results));
        System.out.println("Top results:");
        statisticsService.bestResults(results).forEach(r ->
            System.out.printf("%s | %s | %d/%d | %.1f%%%n",r.getStudentName(),r.getQuizTitle(),r.getScore(),r.getMaxScore(),r.getPercentage()));
    }
    private void saveResult(QuizResult result) {
        try {
            Files.createDirectories(resultsFile.getParent());
            boolean header=Files.notExists(resultsFile);
            List<String> rows=new ArrayList<>();
            if(header) rows.add("student,quiz,score,maxScore,completedAt");
            rows.add(result.toCsv());
            Files.write(resultsFile,rows,StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
        } catch(Exception ex) { throw new DataAccessException("Could not save result",ex); }
    }
    private List<QuizResult> loadResults() {
        if(Files.notExists(resultsFile)) return new ArrayList<>();
        try {
            List<QuizResult> results=new ArrayList<>();
            for(String row:Files.readAllLines(resultsFile,StandardCharsets.UTF_8)) {
                if(row.startsWith("student,") || row.isBlank()) continue;
                try {
                    String[] p=row.split(",",-1);
                    results.add(new QuizResult(p[0],p[1],Integer.parseInt(p[2]),Integer.parseInt(p[3])));
                } catch(RuntimeException ignored) { System.err.println("Skipped damaged result row"); }
            }
            return results;
        } catch(Exception ex) { throw new DataAccessException("Could not load results",ex); }
    }
}
