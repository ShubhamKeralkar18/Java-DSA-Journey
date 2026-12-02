// Q1: Take an integer input from the user and check whether it is Even or Odd.
package Day02_Conditions;

import java.util.Scanner;

public class EvenOdd {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number : ");
        int num = sc.nextInt();
        
        if(num % 2 == 0){
            System.out.println("number " + num + ",is Even");
        }
        else{
            System.out.println("Number " + num + " is Odd");
        }
    }
    
}
