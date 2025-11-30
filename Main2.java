import java.util.Random;

public class Main2 {
    public static void main(String[] args) {

        Random r = new Random();

        double[][] a = new double[4][5];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                a[i][j] = r.nextDouble() * 50;
            }
        }

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {

                if (i % 2 == 1 || j % 2 == 1) {
                    a[i][j] = Math.sqrt(a[i][j]);
                }
            }
        }

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}
