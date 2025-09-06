import java.util.Scanner;

public class QuizwithExceptionsCaught {
    private static String[] questions = {
            "What is the capital of France? A.Vichy  B.Paris  C.Saint Malo",
            "What is the currency of Canada? A.Canadian Dollar  B.Canadian Frank  C.Canadian Euro",
            "Who is the founder of Microsoft? A.Peter Griffin  B.Jeff Bezos  C.Bill Gates",
            "What is the largest country in the world? A.Russia  B.Greenland  C.India",
            "What is the fourth largest country in the world? A.China  B.France  C.The United States",
            "What is the highest mountain in the world? A.Mount Everest  B.Mount Rushmore  C.Mount Wycheproof",
            "What is the most successful multimedia franchise of all time? A.Pokemon  B.Mario  C.Call of Duty",
            "What game most recently won Best Multiplayer Game of the yet during the Game Awards? A.Overwatch 2  B.Splatoon 3  C.Call of Duty: MW2",
            "What is highest sold game of all time? A.Fortnite  B.Minecraft  C.Pokemon Red",
            "What is the largest desert in the world? A.California  B.Texas  C.Sahara"
    };

    private static char[] answers = {'B', 'A', 'C', 'A', 'C', 'A', 'A', 'B', 'B', 'C'};

  
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = 0;

      
        for (int i = 0; i < questions.length; i++) {
            boolean isAnswered = false;
            while (!isAnswered) {
                System.out.println("Question " + (i + 1) + ": " + questions[i]);
                System.out.print("Your answer (A, B, or C): ");
                try {
                    char response = scanner.nextLine().toUpperCase().charAt(0);
                    if (response == answers[i]) {
                        System.out.println("Correct!");
                        score++;
                    } else {
                        System.out.println("Incorrect.");
                    }
                    isAnswered = true;
                } catch (StringIndexOutOfBoundsException e) {
                    System.out.println("Please enter a valid response (A, B, or C).");
                }
            }
        }

      
        System.out.println("You scored " + score + " out of " + questions.length + " questions.");
        scanner.close();
    }
}