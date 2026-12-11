# Quiz / Exam Application — Java OOP

A console-based Java application for taking a short Java OOP quiz, searching the question bank and reviewing score statistics.

## Requirements
- Java 17 or newer
- No external libraries

## Run
From the project root:
```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out com.quizapp.ui.ConsoleApp
```
On Windows PowerShell:
```powershell
Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName } | Set-Content sources.txt
javac -d out @sources.txt
java -cp out com.quizapp.ui.ConsoleApp
```

The first run creates `data/questions.txt` with sample questions. Quiz results are appended to `data/results.csv`. Keep the `data` directory next to the project when running.

## Menu
1. Start quiz (5-minute time limit)
2. Search questions by keyword
3. View and sort the question bank
4. View average score, attempts per student and top results
0. Exit

For multi-choice questions, enter answers separated by commas, e.g. `int, boolean, double`.

## OOP design
- `Question` is an abstract base class implementing `Scorable` and `Validatable`
- `ChoiceQuestion` extends `Question`; `SingleChoiceQuestion` and `MultiChoiceQuestion` extend `ChoiceQuestion` (three levels including the concrete classes)
- `TrueFalseQuestion` is another `Question` subtype
- `Repository<T>` is a generic repository abstraction; `FileQuestionRepository` implements it
- `QuestionFactory` demonstrates the Factory design pattern
- Custom exceptions: `InvalidAnswerException` and `DataAccessException`
- Collections: `List`, `Set`, `Map`; ordering through `Comparable` and `Comparator`
- Stream API: search, sorting, type counts, average percentage, top results and attempts per student
- Persistence uses `Path` and `Files`

## Packages
- `model` — domain classes and interfaces
- `repository` — generic repository contract and file implementation
- `service` — quiz logic, statistics, factory and exceptions
- `ui` — console menu and application entry point

## Important limitations / next improvements
The time limit is checked between questions, so a user who leaves an answer prompt open can exceed the nominal limit. The CSV parser is intentionally simple and is suitable for the sample names and titles used in this coursework. A production version should use a robust CSV library, stronger input handling and a dedicated timer thread.

## Git history
The rubric asks for 10+ meaningful commits over 3+ weeks. Do not fabricate commit dates or history. Use the suggested commit plan in `docs/GIT_COMMIT_PLAN.md` and make genuine commits as you build, test and improve the project.
