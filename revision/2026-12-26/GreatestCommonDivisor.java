// Panda-prepared practice example for independent revision (Day 7 level).
// Problem: Find the greatest common divisor of two positive integers.
// Example: 24 and 18 -> 6. Try: 17 and 5 -> 1.
import java.util.Scanner;

public class GreatestCommonDivisor {
    static int gcd(int a, int b) {
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two positive integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a <= 0 || b <= 0) {
            System.out.println("Enter positive integers only.");
        } else {
            System.out.println("GCD: " + gcd(a, b));
        }
        sc.close();
    }
}
