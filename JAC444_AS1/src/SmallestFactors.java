import java.util.Scanner;

public class SmallestFactors {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //user input
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        //calling method to find display smallest factor (desc)
        findSmallestFactors(number);

        input.close();
    }

    public static void findSmallestFactors(int num) {
        printFactorsDecreasing(num, 2);
        System.out.println(".");
    }

    //using recursion, printing the numbers in descending order
    public static void printFactorsDecreasing(int num, int factor) {
        if (num == 1) {
            return; //return if there are no more factors
        }

        int smallestFactor = factor;
        while (smallestFactor <= num && num % smallestFactor != 0) {
            smallestFactor++;
        }

        //recusrsion
        printFactorsDecreasing(num / smallestFactor, smallestFactor);

        //printing the current factor
        if (num / smallestFactor == 1) {
            System.out.print(smallestFactor); //if this is the last factor in the list, dont print a comma at the end, using % to do this
        } else {
            System.out.print(smallestFactor + ", ");
        }
    }
}