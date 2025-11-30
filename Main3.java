import java.util.Scanner;
import java.util.Random;

public class Main3 {
    public static int calculateSimpleSum(int[][] matrix) {
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                sum += matrix[i][j];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        final int SIZE = 5;
        int[][] userMatrix = new int[SIZE][SIZE];
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Заповнення матриці " + SIZE + "x" + SIZE + " випадковими числами");
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                userMatrix[i][j] = rand.nextInt(9) + 1;
            }
        }

        System.out.println("Створена матриця:");
        for (int[] row : userMatrix) {
            System.out.print("[ ");
            for (int element : row) {
                System.out.printf("%2d ", element);
            }
            System.out.println("]");
        }

        int simpleResult = calculateSimpleSum(userMatrix);
        System.out.println("\nРозрахована 'сума елементів' (замість визначника 5х5): " + simpleResult);

        scanner.close();
    }
}