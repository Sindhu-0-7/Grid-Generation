import java.util.*;

public class GridGeneration {

    private static final int MIN = 2;
    private static final int MAX = 20;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = readSize(sc);
        int[][] grid = generateGrid(n);

        System.out.println("\nStep 1:");
        System.out.println("Enter array size (for NxN array): " + n);
        System.out.println("Generated 2D array:\n");

        printGrid(grid, -1);

        int x = readHighlight(sc);

        System.out.println("\nStep 2:");
        System.out.println("Enter a number to highlight (even number 2–20): " + x);
        System.out.println("Array with " + x + " highlighted:\n");

        int count = printGrid(grid, x);

        System.out.println("\nNumber " + x + " appeared " + count + " time(s).");
    }

    private static int readSize(Scanner sc) {
        while (true) {
            System.out.print("Enter array size (for NxN array): ");
            String s = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(s);
                if (n > 0) return n;
            } catch (Exception ignored) {}
            System.out.println("Invalid size. Please enter a positive number.");
        }
    }

    private static int readHighlight(Scanner sc) {
        while (true) {
            System.out.print("Enter a number to highlight (even number 2–20): ");
            String s = sc.nextLine().trim();
            try {
                int x = Integer.parseInt(s);
                if (x >= MIN && x <= MAX && x % 2 == 0) return x;
            } catch (Exception ignored) {}
            System.out.println("Invalid choice. Enter an EVEN number between 2 and 20.");
        }
    }

    private static int[][] generateGrid(int n) {
        int[][] g = new int[n][n];
        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                g[i][j] = MIN + (rand.nextInt(10) * 2);
            }
        }
        return g;
    }

    private static int printGrid(int[][] grid, int highlight) {
        int n = grid.length;
        int count = 0;

        System.out.print("   ");
        for (int c = 0; c < n; c++) {
            System.out.printf("  %02d  ", c);
        }
        System.out.println();

        printBorder(n);

        for (int r = 0; r < n; r++) {
            System.out.printf("%02d ", r);
            for (int c = 0; c < n; c++) {
                int val = grid[r][c];

                if (val == highlight) {
                    System.out.printf("|[%2d]|", val);
                    count++;
                } else {
                    System.out.printf("| %2d |", val);
                }
            }
            System.out.println();
            printBorder(n);
        }

        return count;
    }

    private static void printBorder(int n) {
        System.out.print("   ");
        for (int i = 0; i < n; i++) {
            System.out.print("+-----");
        }
        System.out.println("+");
    }
}