import java.util.*;

class Question {
    String question;
    String[] options;
    int correctAnswer; // index of the correct option (0-3)

    Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

class Quiz {
    List<Question> questions;
    int score;

    Quiz() {
        questions = new ArrayList<>();
        score = 0;

        // Add questions
        questions.add(new Question(
                "What is the size of int in Java?",
                new String[]{"2 bytes", "4 bytes", "8 bytes", "Depends on system"},
                1));

        questions.add(new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[]{"this", "super", "extends", "implements"},
                2));

        questions.add(new Question(
                "Which of the following is not a Java feature?",
                new String[]{"Object-oriented", "Secure", "Portable", "Pointer arithmetic"},
                3));

        questions.add(new Question(
                "Who invented Java?",
                new String[]{"James Gosling", "Dennis Ritchie", "Guido van Rossum", "Bjarne Stroustrup"},
                0));
    }

    void start() {
        Scanner sc = new Scanner(System.in);

        System.out.println("-------- Welcome to Java Quiz --------");

        int questionNumber = 1;

        for (Question q : questions) {
            System.out.println("\nQ" + questionNumber + ": " + q.question);

            for (int i = 0; i < q.options.length; i++) {
                System.out.println((i + 1) + ". " + q.options[i]);
            }

            System.out.print("Enter your answer (1-4): ");
            int ans = sc.nextInt() - 1;

            if (ans == q.correctAnswer) {
                System.out.println("✔ Correct!");
                score++;
            } else {
                System.out.println("✘ Wrong! Correct answer is: " + (q.correctAnswer + 1));
            }

            questionNumber++;
        }

        System.out.println("\n--------- Quiz Completed ---------");
        System.out.println("Your Score: " + score + "/" + questions.size());
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Quiz quiz = new Quiz();
        quiz.start();
    }
}
