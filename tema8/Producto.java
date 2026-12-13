import java.util.Scanner;

public class Producto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[3][3], b = new int[3][3], c = new int[3][3];

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++) a[i][j] = sc.nextInt();
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++) b[i][j] = sc.nextInt();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) c[i][j] += a[i][k] * b[k][j];
            }
        }
        System.out.println("Matriz A:"); mostrar(a);
        System.out.println("Matriz B:"); mostrar(b);
        System.out.println("Resultado:"); mostrar(c);
    }

    static void mostrar(int[][] m) {
        for (int[] fila : m) {
            for (int n : fila) System.out.print(n + "\t");
            System.out.println();
        }
    }
}