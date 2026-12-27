import java.util.Scanner;

/*
 * Panda-prepared for independent revision (Day 1-7).
 * Problem: Check whether a positive integer equals the sum of its
 * positive divisors excluding itself (a perfect number).
 *
 * Sample: 28 -> true (1 + 2 + 4 + 7 + 14 = 28)
 * Edge cases: 1 -> false, 0 -> false, -6 -> false.
 * Try solving independently before reading the method.
 */
public class PerfectNumber {
    public static boolean isPerfect(int n) {
        if (n <= 1) {
            return false;
        }

        long sum = 0;
        // A proper divisor of n cannot be greater than n / 2.
        for (int divisor = 1; divisor <= n / 2; divisor++) {
            if (n % divisor == 0) {
                sum += divisor;
            }
        }
        return sum == n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        System.out.println("Perfect number: " + isPerfect(n));
        sc.close();
    }
}
