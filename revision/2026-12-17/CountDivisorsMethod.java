import java.util.Scanner;

// Revision exercise: count the positive divisors of an integer greater than 0.
// Example: 12 has 6 divisors (1, 2, 3, 4, 6, 12).
public class CountDivisorsMethod {
    static int countDivisors(int number) {
        int count = 0;
        // Include the number itself. No divisor other than the number exceeds number / 2.
        for (int candidate = 1; candidate <= number / 2; candidate++) {
            if (number % candidate == 0) {
                count++;
            }
        }
        return count + 1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        if (number > 0) {
            System.out.println(countDivisors(number));
        } else {
            System.out.println("Enter a positive integer.");
        }
        input.close();
    }
}
