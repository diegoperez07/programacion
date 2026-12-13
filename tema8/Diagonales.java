import java.util.Scanner;

public class Diagonales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[5][5];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) m[i][j] = sc.nextInt();
        }

        int sPrin = 0, sSec = 0;
        System.out.print("Principal: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(m[i][i] + " ");
            sPrin += m[i][i];
        }
        System.out.print("\nSecundaria: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(m[i][4 - i] + " ");
            sSec += m[i][4 - i];
        }
        System.out.println("\nSuma principal: " + sPrin + " | Suma secundaria: " + sSec);
    }
}