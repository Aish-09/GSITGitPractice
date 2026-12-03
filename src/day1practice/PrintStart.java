package day1practice;

public class PrintStart {

    public static void pyramidPattern(int n) {
        for (int i = 0; i < n; i++) {
            // Print leading spaces
            for (int j = n - i; j > 1; j--) {
                System.out.print(" ");
            }
            // Print stars for the current row
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int row = 5;
        int column = 3;

        // 1. Print the 5x3 rectangle first
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= column; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println(); // Blank line to separate the two patterns

        // 2. Call the pyramid ONCE after the rectangle loop finishes
        int n = 5;
        pyramidPattern(n);
    }
}