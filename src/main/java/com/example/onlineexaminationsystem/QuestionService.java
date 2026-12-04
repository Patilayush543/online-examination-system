package com.example.onlineexaminationsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class QuestionService {

    private final Map<String, List<Question>> questionBank = new ConcurrentHashMap<>();
    private final Map<String, String> exams = new LinkedHashMap<>();

    public QuestionService() {
        exams.put("java", "Java Programming");
        exams.put("ds", "Data Structures");
        exams.put("dbms", "Database Management System");
        exams.put("web", "Web Technology");
        questionBank.put("java", createSampleQuestions("java"));
        questionBank.put("ds", createSampleQuestions("ds"));
        questionBank.put("dbms", createSampleQuestions("dbms"));
        questionBank.put("web", createSampleQuestions("web"));
    }

    public synchronized Map<String, String> getExams() {
        return new LinkedHashMap<>(exams);
    }

    public synchronized String addSubject(String subjectName) {
        if (subjectName == null || subjectName.trim().isEmpty() || subjectName.trim().length() > 80) {
            throw new IllegalArgumentException("Enter a subject name with 1 to 80 characters.");
        }

        String name = subjectName.trim();
        String key = name.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
        if (key.isEmpty()) {
            throw new IllegalArgumentException("Subject names must include letters or numbers.");
        }
        if (exams.containsKey(key) || exams.values().stream().anyMatch(existing ->
                existing.equalsIgnoreCase(name))) {
            throw new IllegalArgumentException("That subject already exists.");
        }

        exams.put(key, name);
        questionBank.put(key, new ArrayList<>());
        return key;
    }

    public List<Question> getQuestions(String exam) {
        List<Question> questions = questionBank.get(exam);
        if (questions == null) {
            return Collections.emptyList();
        }
        synchronized (questions) {
            return new ArrayList<>(questions);
        }
    }

    public void addQuestion(String exam, String question, String optionA, String optionB,
                            String optionC, String optionD, String correctAnswer) {
        List<Question> questions = questionBank.get(exam);
        if (questions == null) {
            throw new IllegalArgumentException("Unknown exam: " + exam);
        }
        synchronized (questions) {
            questions.add(new Question(questions.size() + 1, question, optionA, optionB,
                    optionC, optionD, correctAnswer));
        }
    }

    private List<Question> createSampleQuestions(String exam) {
        List<Question> questions = new ArrayList<>();

        // =====================================
        // 1. JAVA PROGRAMMING - 10 QUESTIONS
        // =====================================

        if ("java".equalsIgnoreCase(exam)) {

            questions.add(new Question(1,
                "Which language is used for Android development?",
                "Java", "Python", "HTML", "CSS", "A"));

            questions.add(new Question(2,
                "Which keyword is used to create a class?",
                "function", "class", "define", "new", "B"));

            questions.add(new Question(3,
                "Which method is the entry point of Java?",
                "start()", "run()", "main()", "execute()", "C"));

            questions.add(new Question(4,
                "Which of these is not a Java primitive data type?",
                "int", "float", "boolean", "decimal", "D"));

            questions.add(new Question(5,
                "Which keyword is used for inheritance?",
                "extends", "implements", "inherits", "super", "A"));

            questions.add(new Question(6,
                "Which concept allows multiple methods with the same name?",
                "Inheritance", "Method Overloading",
                "Encapsulation", "Abstraction", "B"));

            questions.add(new Question(7,
                "Which symbol is used to end a Java statement?",
                ":", ".", ";", ",", "C"));

            questions.add(new Question(8,
                "Which package contains the Scanner class?",
                "java.io", "java.util", "java.lang", "java.net", "B"));

            questions.add(new Question(9,
                "Which keyword is used to create an object?",
                "class", "object", "create", "new", "D"));

            questions.add(new Question(10,
                "Which feature allows Java to run on different platforms?",
                "Platform Independence",
                "Multiple Inheritance",
                "Pointers",
                "Operator Overloading", "A"));
        }

        // =====================================
        // 2. DATA STRUCTURES - 10 QUESTIONS
        // =====================================

        else if ("ds".equalsIgnoreCase(exam)) {

            questions.add(new Question(1,
                "Which data structure follows FIFO?",
                "Stack", "Queue", "Tree", "Graph", "B"));

            questions.add(new Question(2,
                "Which data structure follows LIFO?",
                "Queue", "Array", "Stack", "Tree", "C"));

            questions.add(new Question(3,
                "Which data structure stores elements sequentially?",
                "Array", "Tree", "Graph", "Queue", "A"));

            questions.add(new Question(4,
                "Which data structure uses nodes and pointers?",
                "Array", "Stack", "Linked List", "Matrix", "C"));

            questions.add(new Question(5,
                "Which traversal visits the root node first?",
                "Inorder", "Preorder", "Postorder", "Level Order", "B"));

            questions.add(new Question(6,
                "Which data structure is used in recursion?",
                "Queue", "Array", "Stack", "Graph", "C"));

            questions.add(new Question(7,
                "What is the worst-case time complexity of linear search?",
                "O(1)", "O(log n)", "O(n)", "O(n²)", "C"));

            questions.add(new Question(8,
                "Which data structure represents hierarchical data?",
                "Stack", "Queue", "Array", "Tree", "D"));

            questions.add(new Question(9,
                "Which algorithm is used for sorting?",
                "Binary Search", "Bubble Sort",
                "Linear Search", "DFS", "B"));

            questions.add(new Question(10,
                "Which data structure is used in Breadth First Search?",
                "Stack", "Queue", "Tree", "Array", "B"));
        }

        // =====================================
        // 3. DATABASE MANAGEMENT SYSTEM - 10 QUESTIONS
        // =====================================

        else if ("dbms".equalsIgnoreCase(exam)) {

            questions.add(new Question(1,
                "What does DBMS stand for?",
                "Database Management System",
                "Data Backup Management System",
                "Database Main System",
                "Data Management Software", "A"));

            questions.add(new Question(2,
                "Which language is used to query databases?",
                "HTML", "SQL", "CSS", "Java", "B"));

            questions.add(new Question(3,
                "Which key uniquely identifies a record?",
                "Foreign Key", "Candidate Key",
                "Primary Key", "Alternate Key", "C"));

            questions.add(new Question(4,
                "Which command is used to retrieve data?",
                "INSERT", "UPDATE", "DELETE", "SELECT", "D"));

            questions.add(new Question(5,
                "Which SQL command removes a table?",
                "DROP", "DELETE", "UPDATE", "SELECT", "A"));

            questions.add(new Question(6,
                "What is the full form of SQL?",
                "Simple Query Language",
                "Structured Query Language",
                "Standard Question Language",
                "System Query Language", "B"));

            questions.add(new Question(7,
                "Which key establishes a relationship between tables?",
                "Primary Key", "Super Key",
                "Foreign Key", "Unique Key", "C"));

            questions.add(new Question(8,
                "Which normal form removes partial dependency?",
                "1NF", "2NF", "3NF", "BCNF", "B"));

            questions.add(new Question(9,
                "Which command is used to add records?",
                "INSERT", "UPDATE", "DELETE", "DROP", "A"));

            questions.add(new Question(10,
                "Which of these is a DBMS?",
                "MS Word", "Photoshop", "MySQL", "PowerPoint", "C"));
        }

        // =====================================
        // 4. WEB TECHNOLOGY - 10 QUESTIONS
        // =====================================

        else if ("web".equalsIgnoreCase(exam)) {

            questions.add(new Question(1,
                "What does HTML stand for?",
                "Hyper Text Markup Language",
                "High Text Machine Language",
                "Hyperlinks Text Mark Language",
                "Home Tool Markup Language", "A"));

            questions.add(new Question(2,
                "Which tag is used to create a hyperlink?",
                "<link>", "<a>", "<href>", "<url>", "B"));

            questions.add(new Question(3,
                "Which language is used for styling web pages?",
                "Java", "Python", "CSS", "SQL", "C"));

            questions.add(new Question(4,
                "Which tag is used to insert an image?",
                "<image>", "<picture>", "<src>", "<img>", "D"));

            questions.add(new Question(5,
                "Which attribute specifies an image path?",
                "src", "href", "alt", "link", "A"));

            questions.add(new Question(6,
                "Which language makes web pages interactive?",
                "HTML", "JavaScript", "CSS", "SQL", "B"));

            questions.add(new Question(7,
                "Which HTML tag creates an ordered list?",
                "<ul>", "<li>", "<ol>", "<list>", "C"));

            questions.add(new Question(8,
                "Which CSS property changes text color?",
                "font-style", "background", "text-size", "color", "D"));

            questions.add(new Question(9,
                "What does URL stand for?",
                "Uniform Resource Locator",
                "Universal Record Link",
                "Uniform Reference Link",
                "Universal Resource Language", "A"));

            questions.add(new Question(10,
                "Which protocol is used for secure web communication?",
                "HTTP", "HTTPS", "FTP", "SMTP", "B"));
        }

        return questions;
    }
}