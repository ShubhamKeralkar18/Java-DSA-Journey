// Assisted revision material - 16 December 2026.
// Practice: array traversal and comparison. Time O(n), space O(1).
public class ArrayRevision {
    static int findMax(int[] numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] numbers = {12, 5, 28, 9, 17};
        System.out.println("Maximum: " + findMax(numbers)); // Expected: 28
    }
}
