import java.util.Scanner;

public class CountTrailingZeros {
    // Practice: Count the consecutive zeros at the end of an integer.
    // Examples: 12000 -> 3, 10203 -> 0, 0 -> 1.
    public static int countTrailingZeros(int number) {
        if (number == 0) {
            return 1;
        }

        int count = 0;
        while (number % 10 == 0) {
            count++;
            number /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        System.out.println(countTrailingZeros(number));
        scanner.close();
    }
}
