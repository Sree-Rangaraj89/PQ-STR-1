import java.util.Scanner;

public class NonZeroRow1 {

    public static boolean isNonZeroRow(int r, int[][] array2D) {
        // Iterate through the specified row
        for (int i = 0; i < array2D[r].length; i++) {
            // If any element is zero, return false
            if (array2D[r][i] == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of rows in the array: ");
        int rows = scanner.nextInt();
        System.out.print("Enter the number of columns in the array: ");
        int cols = scanner.nextInt();

        int[][] array2D = new int[rows][cols];

        // Ask the user to input the elements of the 2D array
        System.out.println("Enter the elements of the 2D array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                array2D[i][j] = scanner.nextInt();
            }
        }

        // Ask the user to input the row index to check
        System.out.print("Enter the row index to check: ");
        int rowIndex = scanner.nextInt();

        // Check if the specified row is non-zero
        boolean result = isNonZeroRow(rowIndex, array2D);

        // Display the result
        if (result) {
            System.out.println("Row " + rowIndex + " is a non-zero row.");
        } else {
            System.out.println("Row " + rowIndex + " contains zero(s).");
        }
    }
    
}