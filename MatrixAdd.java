import java.util.Scanner;

public class MatrixAdd {
    public static void main(String[] args) {
        int[][] arr1 = new int[3][3];
        int[][] arr2 = new int[3][3];
        int[][] arr3 = new int[3][3];

        Scanner scanner = new Scanner(System.in);

        // Input for matrix 1
        System.out.println("Enter elements for matrix 1:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr1[i][j] = scanner.nextInt();
            }
        }

        // Input for matrix 2
        System.out.println("Enter elements for matrix 2:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr2[i][j] = scanner.nextInt();
            }
        }

        // Adding the matrices
        System.out.println("Sum of Matrices:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr3[i][j] = arr1[i][j] + arr2[i][j];
                System.out.print(arr3[i][j] + " ");
            }
            System.out.println();
        }
    }
}
