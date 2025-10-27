import java.util.Scanner;

public class GreatestCommonDivisor {

    // to compute the greatest common divispr
    public static int gcd(int n1, int n2) {
        int gcd = 1; // initial greatest common divisor
        int k = 2; // possible divisor
        while (k <= n1 && k <= n2) {
            if (n1 % k == 0 && n2 % k == 0)
                gcd = k; // update gcd
            k++;
        }
        return gcd;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int n1 = input.nextInt();

        System.out.print("Enter second integer: ");
        int n2 = input.nextInt();

        System.out.println("The greatest common divisor for " + n1 + " and " + n2 + " is " + gcd(n1, n2));
    }
}
