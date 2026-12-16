// Assisted revision material - 16 December 2026.
// Practice: loops, conditionals, modulo and integer division.
public class DigitRevision {
    // Methods accept non-negative integers.
    static int sumOddDigits(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            if (digit % 2 != 0) sum += digit;
            n /= 10;
        }
        return sum;
    }

    static int countDigitsGreaterThanFive(int n) {
        int count = 0;
        while (n > 0) {
            if (n % 10 > 5) count++;
            n /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        int n = 73926;
        System.out.println(sumOddDigits(n)); // Expected: 19
        System.out.println(countDigitsGreaterThanFive(n)); // Expected: 3
    }
}
