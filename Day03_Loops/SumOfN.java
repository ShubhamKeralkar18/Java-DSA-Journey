// Q2: Take an integer n from the user and calculate the sum of first n natural numbers (1 + 2 + 3 + ... + n).
package Day03_Loops;
import java.util.Scanner;

public class SumOfN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }

        System.out.println("Total Sum = " + sum);
    }
}