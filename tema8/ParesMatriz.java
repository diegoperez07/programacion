import java.util.Random;

public class ParesMatriz {
    public static void main(String[] args) {
        int[][] m = new int[5][5];
        Random r = new Random();
        int pares = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                m[i][j] = r.nextInt(100) + 1;
                if (m[i][j] % 2 == 0) pares++;
            }
        }
        int impares = 25 - pares;
        System.out.println("Pares: " + pares + " | Impares: " + impares);
        System.out.println("Porcentaje pares: " + (pares * 100.0 / 25) + "%");
    }
}