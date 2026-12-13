import java.util.Scanner;

public class TresEnRaya {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] t = {{'-','-','-'},{'-','-','-'},{'-','-','-'}};
        char turno = 'X';
        int jugadas = 0;

        while (jugadas < 9) {
            for (char[] f : t) System.out.println(f[0] + " " + f[1] + " " + f[2]);
            System.out.print("Turno " + turno + " (fila col 0-2): ");
            int f = sc.nextInt(), c = sc.nextInt();
            if (t[f][c] != '-') continue;
            t[f][c] = turno;
            jugadas++;

            if (gana(t, turno)) {
                System.out.println("Gana " + turno);
                return;
            }
            turno = (turno == 'X') ? 'O' : 'X';
        }
        System.out.println("Empate");
    }

    static boolean gana(char[][] t, char j) {
        for (int i = 0; i < 3; i++) {
            if (t[i][0] == j && t[i][1] == j && t[i][2] == j) return true;
            if (t[0][i] == j && t[1][i] == j && t[2][i] == j) return true;
        }
        return (t[0][0] == j && t[1][1] == j && t[2][2] == j) ||
               (t[0][2] == j && t[1][1] == j && t[2][0] == j);
    }
}