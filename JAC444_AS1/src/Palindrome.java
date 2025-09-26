import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        //checking if the number is a palindrome by calling the method
        if (isPalindrome(number)) {
            System.out.println(number + " is a palindrome.");
        } else {
            System.out.println(number + " is not a palindrome.");
        }

        input.close();
    }

    //method to check if the passed number is a palindrome
    public static boolean isPalindrome(int num) {
        //handling negatives w/ absolute value
        int originalNum = Math.abs(num);
        int reversedNum = 0;
        int tempNum = originalNum;

        //reversing the numbr with numerics and not strings
        while (tempNum > 0) {
            //get the last digit
            int digit = tempNum % 10;
            //make the reversed number
            reversedNum = reversedNum * 10 + digit;
            //remove last digit
            tempNum = tempNum / 10;
        }

        //comparing original and reversed number
        return originalNum == reversedNum;
    }
}