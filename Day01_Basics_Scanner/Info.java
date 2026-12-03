// Q1: Take basic user details as input using Scanner and print them.
package Day01_Basics_Scanner;
import java.util.Scanner;
public class Info {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int age = sc.nextInt();
        System.out.println("Hello"+ name + ", you are " + age + " years old ");
    }   
    
}
