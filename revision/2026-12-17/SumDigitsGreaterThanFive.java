import java.util.Scanner;

// Revision exercise: add only the digits strictly greater than 5.
// Example: 72681 -> 7 + 6 + 8 = 21. The digit 5 is excluded.
public class SumDigitsGreaterThanFive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long remaining = Math.abs((long) input.nextInt());
        int sum = 0;

        while (remaining > 0) {
            int digit = (int) (remaining % 10);
            if (digit > 5) {
                sum += digit;
            }
            remaining /= 10;
        }

        System.out.println(sum);
        input.close();
    }
}
