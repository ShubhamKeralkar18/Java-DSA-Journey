import java.util.Scanner;

// Day 7 revision: count neighboring pairs of equal digits.
// Example: 122333 has three pairs: one 22 and two overlapping 33s.
public class CountAdjacentEqualDigits {
    static int countPairs(int number) {
        int count = 0;
        int previous = number % 10;
        number /= 10;

        while (number > 0) {
            int current = number % 10;
            if (current == previous) {
                count++;
            }
            previous = current;
            number /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        if (number < 0) {
            System.out.println("Enter a non-negative integer.");
        } else {
            System.out.println(countPairs(number));
        }
        input.close();
    }
}
