// Q2: Take an integer n from the user and count the total number of digits in it.
package Day04_LoopLogic;

import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int count = 0;

        while (n > 0) {
            n = n / 10;
            count++;
        }

        System.out.println("Total digits = " + count);
    }
}

