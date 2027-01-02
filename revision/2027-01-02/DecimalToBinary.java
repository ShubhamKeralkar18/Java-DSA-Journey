import java.util.Scanner;

/*
 * Panda-prepared for independent revision | 2027-01-02
 * Topics: Scanner, while loop, remainder, integer division, methods.
 *
 * Problem: Convert a decimal integer from 0 to 1023 to binary.
 * Do not use arrays, strings for conversion, or built-in conversion methods.
 *
 * Sample input: 13
 * Expected output: 1101
 * Edge case: 0 -> 0
 * Upper limit: 1023 -> 1111111111
 * Invalid input (integer outside 0 to 1023): print "Enter a number from 0 to 1023."
 *
 * Hint: Divide by 2 repeatedly. The remainder is the next binary digit
 * from right to left. Use place values 1, 10, 100, ... to build the output.
 */

public class DecimalToBinary {
    static long toBinaryDigits(int number) {
        long binary = 0;
        long place = 1;

        while (number > 0) {
            int bit = number % 2;
            binary = binary + bit * place;
            number = number / 2;
            place = place * 10;
        }

        return binary;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (number < 0 || number > 1023) {
            System.out.println("Enter a number from 0 to 1023.");
        } else {
            System.out.println(toBinaryDigits(number));
        }

        sc.close();
    }
}
