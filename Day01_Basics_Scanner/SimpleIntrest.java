// Q3: Calculate Simple Interest using Principal (P), Rate (R), and Time (T).
package Day01_Basics_Scanner;

import java.util.Scanner;

public class SimpleIntrest {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        double P = sc.nextDouble();
        double R = sc.nextDouble();
        double T = sc.nextDouble();
        double SI = (P*R*T)/100;

        System.out.println("Simple Intrest:" + SI);
    }
}
