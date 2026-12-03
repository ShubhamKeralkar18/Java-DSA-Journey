// Q2: Take numbers as input and perform basic arithmetic operations.
package Day01_Basics_Scanner;
import java.util.Scanner;
public class MathOps {
    public static void main (String args []){
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        
        int sum = a + b;
        int diff = a - b;
        int product = a * b;
        System.out.println("Sum of two no:" + sum);
        System.out.println("Difference of two no:" + diff);
        System.out.println("Product of two no:" + product);
    }
}