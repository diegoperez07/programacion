import java.util.Scanner;

public class SumaMatriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[4][5];
        int suma = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                m[i][j] = sc.nextInt();
                suma += m[i][j];
            }
        }
        System.out.println("Suma total: " + suma);
    }
}