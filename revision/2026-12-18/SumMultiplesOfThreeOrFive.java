import java.util.Scanner;

/**
 * Day 7 revision: sum the numbers from 1 through n divisible by 3 or 5.
 * Count numbers divisible by both only once. Example: n = 15 gives 60.
 */
public class SumMultiplesOfThreeOrFive {
    static long sumMultiples(int n) {
        long sum = 0;
        for (long number = 1; number <= n; number++) {
            if (number % 3 == 0 || number % 5 == 0) {
                sum += number;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        if (n < 0) {
            System.out.println("Enter a non-negative integer.");
        } else {
            System.out.println(sumMultiples(n));
        }
        input.close();
    }
}
