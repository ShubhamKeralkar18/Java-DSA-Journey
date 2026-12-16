// Assisted revision material - nested loops and methods.
public class PatternRevision {
    static void printInvertedTriangle(int rows) {
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        printInvertedTriangle(5);
    }
}
