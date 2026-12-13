import java.util.Scanner;

public class Transpuesta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][4];
        int[][] t = new int[4][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                m[i][j] = sc.nextInt();
                t[j][i] = m[i][j];
            }
        }
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) System.out.print(t[i][j] + "\t");
            System.out.println();
        }
    }
}