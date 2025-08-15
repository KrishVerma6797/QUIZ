import java.util.Scanner;

// Class to represent a question
class Question {
    String questionText;
    String[] options;
    int correctOption; // 1-based index

    public Question(String questionText, String[] options, int correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }

    public boolean isCorrect(int userAnswer) {
        return userAnswer == correctOption;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Questions
        Question[] questions = {
            new Question("Who was the first Prime Minister of India?",
                         new String[]{"Mahatma Gandhi", "Pt. Jawaharlal Nehru", "Sardar Patel", "Indira Gandhi"}, 2),

            new Question("Which planet is known as the Red Planet?",
                         new String[]{"Earth", "Mars", "Jupiter", "Venus"}, 2),

            new Question("What is the capital of France?",
                         new String[]{"Berlin", "Madrid", "Paris", "Rome"}, 3)
        };

        System.out.println("=== Welcome to the Online Quiz ===");
        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\nQ" + (i+1) + ": " + questions[i].questionText);
            for (int j = 0; j < questions[i].options.length; j++) {
                System.out.println((j+1) + ". " + questions[i].options[j]);
            }
            System.out.print("Your answer (1-4): ");
            int answer = sc.nextInt();

            if (questions[i].isCorrect(answer)) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + questions[i].options[questions[i].correctOption - 1]);
            }
        }

        System.out.println("\n=== Quiz Over ===");
        System.out.println("Your Score: " + score + "/" + questions.length);

        sc.close();
    }
}
