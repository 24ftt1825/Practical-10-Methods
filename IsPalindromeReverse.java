import java.util.Scanner;

public class IsPalindromeReverse {

    // method to reverse a number
    public static int reverse(int number) {
        int reversed = 0;
        while (number != 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }
        return reversed;
    }

    // to check if user input is palindrome of generated number
    public static boolean isPalindrome(int number, int reverse) {
        return number == reverse;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // generate a random number between 100 and 999
        int generated = 100 + (int)(Math.random() * 900);

        System.out.print("Enter the reverse of " + generated + ": ");
        int userInput = input.nextInt();

        // check if user entered a 3-digit number
        while (userInput < 100 || userInput > 999) {
            System.out.print("Please enter a 3-digit reverse number of " + generated + ": ");
            userInput = input.nextInt();
        }

        int reversed = reverse(generated);
        boolean result = isPalindrome(reversed, userInput);

        System.out.println("The digit " + userInput + " is palindrome of " + generated + " is " + result + ".");
    }
}
