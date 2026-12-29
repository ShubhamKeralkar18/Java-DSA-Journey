import java.util.Scanner;

/*
 * Panda-prepared practice for independent revision (29 Dec 2026).
 * Problem: Find the difference between the largest and smallest digits
 * of a non-negative integer.
 *
 * Sample input: 58320
 * Sample output: 8
 * Explanation: Largest digit = 8, smallest digit = 0, difference = 8.
 * Edge case: Input 0 -> output 0.
 * Try solving independently before reading the method.
 */
public class DigitRange {
    public static int digitRange(int number) {
        int largest = 0;
        int smallest = 9;

        do {
            int digit = number % 10;
            if (digit > largest) {
                largest = digit;
            }
            if (digit < smallest) {
                smallest = digit;
            }
            number = number / 10;
        } while (number > 0);

        return largest - smallest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Please enter a non-negative integer.");
        } else {
            System.out.println(digitRange(number));
        }

        sc.close();
    }
}
