import java.util.Scanner;

public class MayorMenor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][4];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) m[i][j] = sc.nextInt();
        }

        int max = m[0][0], min = m[0][0];
        int fMax = 0, cMax = 0, fMin = 0, cMin = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                if (m[i][j] > max) { max = m[i][j]; fMax = i; cMax = j; }
                if (m[i][j] < min) { min = m[i][j]; fMin = i; cMin = j; }
            }
        }
        System.out.println("Mayor: " + max + " en [" + fMax + "][" + cMax + "]");
        System.out.println("Menor: " + min + " en [" + fMin + "][" + cMin + "]");
    }
}