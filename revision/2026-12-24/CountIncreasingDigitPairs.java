import java.util.Scanner;

// Day 1-7 revision example (assistant-prepared for independent practice).
// Count adjacent digits that increase from left to right.
// Example: 1223 -> (1, 2) and (2, 3) -> 2 pairs.
public class CountIncreasingDigitPairs {
    static int countIncreasingPairs(int number) {
        long n = number;
        if (n < 0) {
            n = -n;
        }

        int right = (int) (n % 10);
        n /= 10;
        int count = 0;

        while (n > 0) {
            int left = (int) (n % 10);
            if (left < right) {
                count++;
            }
            right = left;
            n /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();
        System.out.println("Increasing adjacent digit pairs: " + countIncreasingPairs(number));
        sc.close();
    }
}
