// Q2: Write a method isEven(int n) that returns true if the number is even, otherwise false.
package Day07_Methods;


import java.util.Scanner;

public class EvenOddMethod {

    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        boolean result = isEven(n);

        if (result) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
}
