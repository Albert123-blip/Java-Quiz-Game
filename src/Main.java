import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //JAVA QUIZ GAME

        String[] questions = {
                "What is the capital of France?",
                "How many days are in a week?",
                "Which planet is known as the Red Planet?",
                "How many legs does a spider have?",
                "What color is the sky on a clear day?"
        };

        String[][] options = {
                {
                        "1. Madrid",
                        "2. Paris",
                        "3. Rome",
                        "4. Berlin"
                },
                {
                        "1. 5",
                        "2. 6",
                        "3. 7",
                        "4. 8"
                },
                {
                        "1. Earth",
                        "2. Mars",
                        "3. Venus",
                        "4. Jupiter"
                },
                {
                        "1. 6",
                        "2. 8",
                        "3. 10",
                        "4. 12"
                },
                {
                        "1. Green",
                        "2. Blue",
                        "3. Red",
                        "4. Yellow"
                }
        };

        int[] answers = {2, 3, 2, 2, 2};
        int score = 0;
        int guess;

        Scanner scanner = new Scanner(System.in);

        System.out.println("******************************");
        System.out.println("Welcome to the Java Quiz Game");
        System.out.println("******************************");

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if (guess == answers[i]) {
                System.out.println("*********");
                System.out.println("CORRECT!");
                System.out.println("*********");
                score++;
            }
            else{
                System.out.println("*********");
                System.out.println("WRONG!");
                System.out.println("*********");
            }
        }

        System.out.println("Your final score is: " + score + " out of " + questions.length);

        scanner.close();
    }
}