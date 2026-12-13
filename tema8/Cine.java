import java.util.Scanner;

public class Cine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] sala = new int[8][10];
        int op;

        do {
            System.out.println("1.Ver 2.Reservar 3.Cancelar 4.Contar 0.Salir");
            op = sc.nextInt();
            if (op == 1) {
                for (int[] f : sala) {
                    for (int a : f) System.out.print(a + " ");
                    System.out.println();
                }
            } else if (op == 2) {
                int f = sc.nextInt(), c = sc.nextInt();
                if (sala[f][c] == 1) System.out.println("Ocupado");
                else sala[f][c] = 1;
            } else if (op == 3) {
                sala[sc.nextInt()][sc.nextInt()] = 0;
            } else if (op == 4) {
                int oc = 0;
                for (int[] f : sala) for (int a : f) oc += a;
                System.out.println("Ocupados: " + oc + " | Libres: " + (80 - oc));
            }
        } while (op != 0);
    }
}