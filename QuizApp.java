import java.util.*;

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
        List<Question> questions = Arrays.asList(
            new Question("Who was the first Prime Minister of India?",
                         new String[]{"Mahatma Gandhi", "Pt. Jawaharlal Nehru", "Sardar Patel", "Indira Gandhi"}, 2),

            new Question("Which planet is known as the Red Planet?",
                         new String[]{"Earth", "Mars", "Jupiter", "Venus"}, 2),

            new Question("What is the capital of France?",
                         new String[]{"Berlin", "Madrid", "Paris", "Rome"}, 3)
        );

        // Shuffle questions
        Collections.shuffle(questions);

        System.out.println("=== Welcome to the Online Quiz ===");
        int score = 0;

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\nQ" + (i+1) + ": " + q.questionText);
            for (int j = 0; j < q.options.length; j++) {
                System.out.println((j+1) + ". " + q.options[j]);
            }
            System.out.print("Your answer (1-4): ");
            int answer = sc.nextInt();

            if (q.isCorrect(answer)) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + q.options[q.correctOption - 1]);
            }
        }

        System.out.println("\n=== Quiz Over ===");
        System.out.println("Your Score: " + score + "/" + questions.size());

        sc.close();
    }
}
