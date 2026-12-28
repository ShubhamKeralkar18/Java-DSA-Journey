import java.util.Scanner;

/*
 * Panda-prepared for independent revision (Day 1-7).
 * Problem: Count the non-zero digits of a non-negative integer that
 * divide the original integer exactly. Count repeated digits separately.
 *
 * Sample: 128 -> 3 (1, 2 and 8 divide 128)
 * Sample: 1012 -> 3 (ignore digit 0, count both 1s and 2)
 * Edge case: 0 -> 0
 * Try solving this independently before reading the method.
 */
public class CountDividingDigits {
    public static int countDividingDigits(int n) {
        int original = n;
        int count = 0;

        while (n > 0) {
            int digit = n % 10;
            // Check digit != 0 first to avoid division by zero.
            if (digit != 0 && original % digit == 0) {
                count++;
            }
            n /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Please enter a non-negative integer.");
        } else {
            System.out.println("Count: " + countDividingDigits(n));
        }
        sc.close();
    }
}
