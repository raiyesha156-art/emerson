import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ANSI Colors
        final String RED = "\u001B[31m";
        final String GREEN = "\u001B[32m";
        final String RESET = "\u001B[0m"; // reset color

        // 10 Questions - CHANGED TO PSYCHOLOGY TOPIC ONLY
        String[] questions = {
            "1. What is 'Gaslighting'?",
            "2. Which tactic makes a person doubt their own memory?",
            "3. What is 'Love Bombing'?",
            "4. What is giving someone silent treatment to control them called?",
            "5. 'Guilt-tripping' is an example of what?",
            "6. What do you call it when someone changes the topic to avoid blame?",
            "7. What is 'Projection' in psychology?",
            "8. Asking for a small favor first, then a big one is called?",
            "9. What is 'Triangulation'?",
            "10. Which one is NOT a sign of manipulation?"
        };

        // Choices
        String[][] choices = {
            {"A. Making someone doubt reality", "B. Giving compliments", "C. Helping a friend", "D. Sharing advice"},
            {"A. Gaslighting", "B. Brainstorming", "C. Teamwork", "D. Coaching"},
            {"A. Ignoring someone", "B. Overwhelming with attention and gifts", "C. Telling the truth", "D. Setting rules"},
            {"A. Active listening", "B. Silent treatment", "C. Positive feedback", "D. Problem solving"},
            {"A. Emotional manipulation", "B. Logical thinking", "C. Time management", "D. Self care"},
            {"A. Deflection", "B. Reflection", "C. Connection", "D. Direction"},
            {"A. Blaming others for your own faults", "B. Taking responsibility", "C. Admitting mistakes", "D. Apologizing"},
            {"A. Foot-in-the-door", "B. Door-in-the-face", "C. Low-ball", "D. Bait-and-switch"},
            {"A. Involving a third person to cause conflict", "B. Working in a group", "C. Team building", "D. Peer support"},
            {"A. Respecting boundaries", "B. Lying", "C. Guilt tripping", "D. Twisting words"}
        };

        // Correct answers
        char[] answers = { 'A', 'A', 'B', 'B', 'A', 'A', 'A', 'A', 'A', 'A' };

        char[] userAnswers = new char[10];
        int score = 0;

        System.out.println("=================================");
        System.out.println(" PSYCHOLOGY QUIZ GAME");
        System.out.println("=================================");
        System.out.println("There are 10 questions.");
        System.out.println("Choose A, B, C, or D.");
        System.out.println("Each correct answer is worth 1 point.");
        System.out.println();

        // Quiz
        for (int i = 0; i < 10; i++) {
            System.out.println(questions[i]);
            for (int j = 0; j < 4; j++) {
                System.out.println(choices[i][j]);
            }
            System.out.print("Your answer: ");
            char answer = input.next().toUpperCase().charAt(0);

            while (answer!= 'A' && answer!= 'B' && answer!= 'C' && answer!= 'D') {
                System.out.print(RED + "Invalid answer. Please enter A, B, C, or D: " + RESET); // ERROR IN RED
                answer = input.next().toUpperCase().charAt(0);
            }

            userAnswers[i] = answer;

            if (answer == answers[i]) {
                score++;
                System.out.println(GREEN + "Correct!\n" + RESET); // Correct in Green
            } else {
                System.out.println(RED + "Wrong!\n" + RESET); // Wrong in Red
            }
        }

        double percentage = (score / 10.0) * 100;

        String category;
        if (percentage >= 90) {
            category = "EXCELLENT";
        } else if (percentage >= 80) {
            category = "VERY GOOD";
        } else if (percentage >= 75) {
            category = "GOOD";
        } else if (percentage >= 60) {
            category = "PASSED";
        } else {
            category = RED + "FAILED" + RESET; // FAILED in Red
        }

        // Show results
        System.out.println("=================================");
        System.out.println(" QUIZ RESULT");
        System.out.println("=================================");
        System.out.println("Score : " + score + " / 10");
        System.out.println("Percentage : " + percentage + "%");
        System.out.println("Result : " + category);
        System.out.println();

        // Answer Review
        System.out.println("=================================");
        System.out.println(" ANSWER REVIEW");
        System.out.println("=================================");
        for (int i = 0; i < 10; i++) {
            System.out.println("Question " + (i + 1));
            if (userAnswers[i] == answers[i]) {
                System.out.println("Your answer : " + GREEN + userAnswers[i] + RESET);
                System.out.println("Status of the answer : " + GREEN + "Correct" + RESET);
            } else {
                System.out.println("Your answer : " + RED + userAnswers[i] + RESET);
                System.out.println("Correct answer: " + GREEN + answers[i] + RESET);
                System.out.println("Status of the answer : " + RED + "Wrong" + RESET);
            }
            System.out.println();
        }
        System.out.println("Thank you for taking the test (:!");
        input.close();
    }
}