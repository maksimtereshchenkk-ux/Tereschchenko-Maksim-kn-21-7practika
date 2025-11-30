import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

public class Main4 {
    public static int[][] getMinor(int[][] originalMatrix, int rowToRemove, int colToRemove) {
        int N = originalMatrix.length;
        int[][] minor = new int[N - 1][N - 1];
        int minorRow = 0;

        for (int i = 0; i < N; i++) {
            if (i == rowToRemove) {
                continue;
            }
            int minorCol = 0;
            for (int j = 0; j < N; j++) {
                if (j == colToRemove) {
                    continue;
                }
                minor[minorRow][minorCol] = originalMatrix[i][j];
                minorCol++;
            }
            minorRow++;
        }
        return minor;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Введіть розмір квадратної матриці: ");
        int size = scanner.nextInt();


        if (size <= 1) {
            System.out.println("Розмір має бути більше 1.");
            scanner.close();
            return;
        }

        int[][] matrixData = new int[size][size];

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matrixData[i][j] = rand.nextInt(10); // Числа від 0 до 9
            }
        }
        System.out.println("Створена матриця:");
        for (int[] row : matrixData) {
            System.out.println(Arrays.toString(row));
        }

        System.out.print("Введіть індекс рядка для виключення (від 0 до " + (size - 1) + "): ");
        int rowIdx = scanner.nextInt();
        System.out.print("Введіть індекс стовпця для виключення (від 0 до " + (size - 1) + "): ");
        int colIdx = scanner.nextInt();

        if (rowIdx < 0 || rowIdx >= size || colIdx < 0 || colIdx >= size) {
            System.out.println("Неправильні індекси.");
            scanner.close();
            return;
        }

        int[][] minorMatrix = getMinor(matrixData, rowIdx, colIdx);

        System.out.println("\nМінор, утворений виключенням рядка " + rowIdx + " та стовпця " + colIdx + ":");
        for (int[] row : minorMatrix) {
            System.out.println(Arrays.toString(row));
        }

        scanner.close();
    }
}