import java.util.Arrays;

public class Main1 {
    public static void main(String[] args) {
        int rowsCount = 5;
        int[][] triangleData = new int[rowsCount][];

        for (int i = 0; i < triangleData.length; i++) {
            triangleData[i] = new int[i + 1];
            for (int j = 0; j < triangleData[i].length; j++) {
                triangleData[i][j] = (i + 1) * 10 + j;
            }
        }

        String longestRowString = Arrays.toString(triangleData[rowsCount - 1]);
        int maxLength = longestRowString.length();

        System.out.println("Масив у звичайному порядку (Піраміда)");

        for (int i = 0; i < triangleData.length; i++) {
            String currentRowString = Arrays.toString(triangleData[i]);
            int padding = (maxLength - currentRowString.length()) / 2;

            String spaces = " ".repeat(padding);

            System.out.println(spaces + currentRowString);
        }

        System.out.println("\nМасив у зворотному порядку (Перевернута піраміда)");

        for (int i = triangleData.length - 1; i >= 0; i--) {
            String currentRowString = Arrays.toString(triangleData[i]);
            int padding = (maxLength - currentRowString.length()) / 2;

            String spaces = " ".repeat(padding);

            System.out.println(spaces + currentRowString);
        }
    }
}