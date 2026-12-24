import java.util.Scanner;

// Day 1-7 revision example (assistant-prepared for independent practice).
// Example: n = 5 -> 1*1 + 3*3 + 5*5 = 35
public class SumOddSquares {
    static long sumOddSquares(int n) {
        long sum = 0;
        for (int i = 1; i <= n; i += 2) {
            sum += (long) i * i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n (0 to 10000): ");
        int n = sc.nextInt();

        if (n < 0 || n > 10000) {
            System.out.println("Enter a number between 0 and 10000.");
        } else {
            System.out.println("Sum of odd squares: " + sumOddSquares(n));
        }
        sc.close();
    }
}
