package com.quizapp.repository;
import com.quizapp.model.*;
import com.quizapp.service.DataAccessException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class FileQuestionRepository implements Repository<Question> {
    private final Path file;
    public FileQuestionRepository(Path file) { this.file = file; }
    @Override public List<Question> findAll() {
        try {
            if (Files.notExists(file)) { seedFile(); }
            List<Question> result = new ArrayList<>();
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                if (line.isBlank() || line.startsWith("#")) continue;
                try { result.add(parse(line)); }
                catch (RuntimeException ex) { System.err.println("Skipped invalid question row: " + ex.getMessage()); }
            }
            return result;
        } catch (IOException ex) { throw new DataAccessException("Cannot read question bank: " + ex.getMessage(), ex); }
    }
    @Override public Optional<Question> findById(String id) {
        return findAll().stream().filter(q -> q.getId().equalsIgnoreCase(id)).findFirst();
    }
    @Override public void save(Question item) {
        List<Question> all = findAll();
        all.removeIf(q -> q.getId().equals(item.getId()));
        all.add(item);
        try { Files.createDirectories(file.getParent()); Files.write(file, all.stream().map(this::serialize).toList(), StandardCharsets.UTF_8); }
        catch (IOException ex) { throw new DataAccessException("Cannot save question bank", ex); }
    }
    private Question parse(String row) {
        String[] p = row.split("\\|", -1);
        if (p.length != 7) throw new IllegalArgumentException("Expected 7 fields");
        String type=p[0], id=p[1], text=p[2]; int points=Integer.parseInt(p[3]);
        List<String> opts = p[4].isBlank()? List.of("True","False") : Arrays.asList(p[4].split("~"));
        return switch(type) {
            case "SINGLE" -> new SingleChoiceQuestion(id,text,points,opts,p[5]);
            case "MULTI" -> new MultiChoiceQuestion(id,text,points,opts,new HashSet<>(Arrays.asList(p[5].split("~"))));
            case "TRUE_FALSE" -> new TrueFalseQuestion(id,text,points,Boolean.parseBoolean(p[5]));
            default -> throw new IllegalArgumentException("Unknown type " + type);
        };
    }
    private String serialize(Question q) {
        return q.getType()+"|"+q.getId()+"|"+q.getText()+"|"+q.getPoints()+"|"+q.getOptionsLine()+"|"+q.getCorrectAnswer()+"|v1";
    }
    private void seedFile() throws IOException {
        Files.createDirectories(file.getParent());
        List<String> sample = List.of(
          "SINGLE|Q1|Which keyword is used to inherit a class in Java?|2|extends~implements~import~package|extends|v1",
          "MULTI|Q2|Which of these are Java primitive types?|2|int~String~boolean~double|int~boolean~double|v1",
          "TRUE_FALSE|Q3|An interface can contain abstract method declarations|1|True~False|true|v1",
          "SINGLE|Q4|Which collection does not allow duplicate elements?|2|List~Set~ArrayList~Queue|Set|v1",
          "TRUE_FALSE|Q5|The main method is the usual entry point of a Java application|1|True~False|true|v1",
          "SINGLE|Q6|Which keyword prevents a class from being inherited?|2|static~final~private~void|final|v1"
        );
        Files.write(file, sample, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
    }
}
