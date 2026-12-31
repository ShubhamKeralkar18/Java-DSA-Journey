import java.util.Scanner;

/*
 * Panda-prepared practice for independent revision (Day 1-7).
 * Problem: Check whether a three-digit number is an Armstrong number.
 * A number is Armstrong if the sum of the cubes of its digits equals it.
 * Sample: 153 -> Armstrong number (1^3 + 5^3 + 3^3 = 153).
 * Edge case: 100 -> Not an Armstrong number.
 * Input outside 100 to 999 -> Enter a three-digit positive number.
 * Concepts: Scanner, while loop, remainder, integer division, methods.
 * Try tracing the loop by hand before reading the solution.
 */
public class ArmstrongThreeDigit {
    static boolean isArmstrong(int number) {
        int remaining = number;
        int sum = 0;

        while (remaining > 0) {
            int digit = remaining % 10;
            sum += digit * digit * digit;
            remaining /= 10;
        }

        return sum == number;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a three-digit positive number: ");
        int number = sc.nextInt();

        if (number < 100 || number > 999) {
            System.out.println("Enter a three-digit positive number.");
        } else if (isArmstrong(number)) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an Armstrong number");
        }

        sc.close();
    }
}
