import java.util.Scanner;

// Panda-prepared example for independent Java revision (Day 1-7).
// Problem: Given a non-negative integer, repeatedly divide it by 2
// using integer division. Count the steps needed to reach zero.
// Example: 13 -> 6 -> 3 -> 1 -> 0, so the answer is 4.
// Edge case: 0 already equals zero, so the answer is 0.
// Practice: Trace the value of number and steps on paper before running.

public class HalvingSteps {
    public static int countSteps(int number) {
        int steps = 0;

        while (number > 0) {
            number = number / 2;
            steps++;
        }

        return steps;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Please enter a non-negative integer.");
        } else {
            System.out.println("Steps to reach zero: " + countSteps(number));
        }

        sc.close();
    }
}
