import java.util.Scanner;

public class Scores {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int numStudents = input.nextInt();

        //creating an array that will store the student scores
        int[] scores = new int[numStudents];

        //reading out the scores inputted
        System.out.print("Enter " + numStudents + " scores, each followed by a space: ");
        for (int i = 0; i < numStudents; i++) {
            scores[i] = input.nextInt();
        }

        //highest score
        int bestScore = findBestScore(scores);

        //displaying the grades
        for (int i = 0; i < numStudents; i++) {
            char grade = calculateGrade(scores[i], bestScore);
            System.out.println("Student " + i + " score is " + scores[i] + ", and their grade is " + grade + ".");
        }

        input.close();
    }

    //finding the best score in the score array
    public static int findBestScore(int[] scores) {
        int best = scores[0];

        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > best) {
                best = scores[i];
            }
        }
        return best;
    }

    //getting the letter grade based on the percent score from input
    public static char calculateGrade(int score, int bestScore) {
        if (score >= bestScore - 10) {
            return 'A';
        } else if (score >= bestScore - 20) {
            return 'B';
        } else if (score >= bestScore - 30) {
            return 'C';
        } else if (score >= bestScore - 40) {
            return 'D';
        } else {
            return 'F';
        }
    }
}