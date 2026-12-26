// Panda-prepared practice example for independent revision (Day 7 level).
// Problem: Print a right-aligned triangle of n rows using nested loops.
// Example for n = 3:
//   *
//  **
// ***
import java.util.Scanner;

public class RightAlignedTriangle {
    static void printTriangle(int n) {
        for (int row = 1; row <= n; row++) {
            for (int space = 1; space <= n - row; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= row; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows (1-20): ");
        int n = sc.nextInt();
        if (n < 1 || n > 20) {
            System.out.println("Enter a number from 1 to 20.");
        } else {
            printTriangle(n);
        }
        sc.close();
    }
}
