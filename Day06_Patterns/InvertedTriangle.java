// Q2: Take an integer n from the user and print an inverted star triangle pattern.
package Day06_Patterns;
import java.util.Scanner;

public class InvertedTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = n; i >= 1; i--) {

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}