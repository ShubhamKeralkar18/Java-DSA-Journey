// Panda-prepared practice example for independent revision (Day 7 level).
// Problem: Count how many times a chosen digit occurs in a non-negative integer.
// Example: 120202, digit 2 -> 3. Edge case: 0, digit 0 -> 1.
import java.util.Scanner;

public class CountDigitOccurrences {
    static int countDigit(int number, int target) {
        if (number == 0) {
            return target == 0 ? 1 : 0;
        }
        int count = 0;
        while (number > 0) {
            int digit = number % 10;
            if (digit == target) {
                count++;
            }
            number /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer and a digit (0-9): ");
        int number = sc.nextInt();
        int target = sc.nextInt();
        if (number < 0 || target < 0 || target > 9) {
            System.out.println("Invalid input.");
        } else {
            System.out.println("Occurrences: " + countDigit(number, target));
        }
        sc.close();
    }
}
