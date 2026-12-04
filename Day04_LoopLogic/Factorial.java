// Q1: Take an integer n from the user and calculate its factorial (1 * 2 * 3 * ... * n).
package Day04_LoopLogic;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int fact = 1;
        int i = 1;

        while (i <= n) {
            fact = fact * i;
            i++;
        }

        System.out.println("Factorial = " + fact);
    }
}
