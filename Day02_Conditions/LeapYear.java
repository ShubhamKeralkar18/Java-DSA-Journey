// Q3: Take a year as input from the user and check whether it is a Leap Year or not.
package Day02_Conditions;
import java.util.Scanner;
public class LeapYear {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Year: ");

        int year = sc.nextInt();
        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)){
            System.out.println("This is Leap Year");
        }
        else{
            System.out.println("This is not Leap Year");
        }
    }
}
