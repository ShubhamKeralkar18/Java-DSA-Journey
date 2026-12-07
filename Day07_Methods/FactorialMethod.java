// Q3: Write a method findFactorial(int n) that calculates and returns the factorial of a number.
package Day07_Methods;


import java.util.Scanner;

public class FactorialMethod {

    public static int findFactorial(int n) {

        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int result = findFactorial(n);

        System.out.println("Factorial = " + result);
    }
}
