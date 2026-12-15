# Java Revision — 15 December 2026

Status: Prepared for practice; not yet completed by the learner.

## Digit extraction using loops
- `n % 10` extracts the last digit of a non-negative integer.
- `n / 10` removes the last digit using integer division.
- A counter tracks digits satisfying a condition.

## Worked example: Count digits greater than 5
```java
public class Main {
    public static void main(String[] args) {
        int n = 583769;
        int count = 0;
        while (n > 0) {
            int digit = n % 10;
            if (digit > 5) {
                count++;
            }
            n /= 10;
        }
        System.out.println(count);
    }
}
```
Expected output: `4` (8, 7, 6, 9).

## Practice (pending)
1. Count even digits in a number.
2. Find the sum of digits.
3. Reverse a number.

These notes are an assistant-prepared revision example. Practice solutions and execution verification are pending.
