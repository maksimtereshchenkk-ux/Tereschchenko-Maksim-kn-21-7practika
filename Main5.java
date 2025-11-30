import java.util.Random;
import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        System.out.print("Размер матрицы: ");
        int n = sc.nextInt();

        int[][] m = new int[n][n];

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                m[r][c] = rnd.nextInt(100); // диапазон другой
            }
        }

        int[][] t = new int[n][n];

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                t[c][r] = m[r][c];
            }
        }

        System.out.println("Исходная матрица:");
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                System.out.print(m[r][c] + " ");
            }
            System.out.println();
        }

        System.out.println("Транспонированная:");
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                System.out.print(t[r][c] + " ");
            }
            System.out.println();
        }
    }
}
