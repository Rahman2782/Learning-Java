import java.util.Scanner;

public class MySorting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //entr three numbers to start
        System.out.print("Enter three numbers: ");
        double num1 = input.nextDouble();
        double num2 = input.nextDouble();
        double num3 = input.nextDouble();

        //number are displayed in asc order via with this method
        displaySortedNumbers(num1, num2, num3);

        input.close();
    }

    //the method to display three numbers in increasing order
    public static void displaySortedNumbers(double num1, double num2, double num3) {
        double smallest, middle, largest;

        //finding the smallest number
        if (num1 <= num2 && num1 <= num3) {
            smallest = num1;
            //finding the middle and largest from remaining two
            if (num2 <= num3) {
                middle = num2;
                largest = num3;
            } else {
                middle = num3;
                largest = num2;
            }
        } else if (num2 <= num1 && num2 <= num3) {
            smallest = num2;
            if (num1 <= num3) {
                middle = num1;
                largest = num3;
            } else {
                middle = num3;
                largest = num1;
            }
        } else {
            smallest = num3;
            if (num1 <= num2) {
                middle = num1;
                largest = num2;
            } else {
                middle = num2;
                largest = num1;
            }
        }

        //displaying the sorted numbers
        System.out.println("The sorted numbers are: " + smallest + " " + middle + " " + largest);
    }
}