import java.util.Scanner;

// Panda-prepared for independent revision (Day 05 + Day 07).
// Task: Count prime numbers in the inclusive range [start, end].
// Input: 1 <= start <= end <= 1000.
// Sample: 1 10 -> Prime count: 4 (2, 3, 5, 7).
// Edge cases: 1 1 -> 0; 2 2 -> 1; 14 16 -> 0.
// Invalid range: 10 1 -> Invalid range.

public class CountPrimesInRange {
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        // A composite number has a divisor no larger than its square root.
        for (int divisor = 2; divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static int countPrimes(int start, int end) {
        int count = 0;
        for (int number = start; number <= end; number++) {
            if (isPrime(number)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();

        if (start < 1 || start > end || end > 1000) {
            System.out.println("Invalid range");
        } else {
            System.out.println("Prime count: " + countPrimes(start, end));
        }
        sc.close();
    }
}
