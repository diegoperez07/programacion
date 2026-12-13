import java.util.Scanner;

public class FilasCols {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[4][4];
        int total = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                m[i][j] = sc.nextInt();
                total += m[i][j];
            }
        }

        for (int i = 0; i < 4; i++) {
            int sFila = 0, sCol = 0;
            for (int j = 0; j < 4; j++) {
                sFila += m[i][j];
                sCol += m[j][i];
            }
            System.out.println("Fila " + i + ": " + sFila + " | Columna " + i + ": " + sCol);
        }
        System.out.println("Total: " + total);
    }
}