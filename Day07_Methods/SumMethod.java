// Q1: Write a method add(int a, int b) that returns the sum of two numbers taken from the user.
package Day07_Methods;

import java.util.Scanner;

public class SumMethod {

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int result = add(a, b);

        System.out.println("Sum = " + result);
    }
}
