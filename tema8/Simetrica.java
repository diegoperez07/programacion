import java.util.Scanner;

public class Simetrica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) m[i][j] = sc.nextInt();
        }

        boolean sim = true;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (m[i][j] != m[j][i]) sim = false;
            }
        }
        System.out.println(sim ? "Es simétrica" : "No es simétrica");
    }
}