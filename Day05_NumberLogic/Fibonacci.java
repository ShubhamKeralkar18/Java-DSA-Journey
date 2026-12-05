// Q3: Take an integer n from the user and print the first n terms of the Fibonacci series.
package Day05_NumberLogic;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        int a = 0;
        int b = 1;

        for (int i = 1; i <= n; i++) {

            System.out.print(a + " ");

            int next = a + b;

            a = b;
            b = next;
        }

        sc.close();
    }
}
