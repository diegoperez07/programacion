import java.util.Scanner;

public class Almacen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][][] stock = new int[3][4][5];
        int[] totalProd = new int[5];
        int maxAlm = 0, maxUnid = -1;

        for (int a = 0; a < 3; a++) {
            int sumaAlm = 0;
            for (int e = 0; e < 4; e++) {
                for (int p = 0; p < 5; p++) {
                    stock[a][e][p] = sc.nextInt();
                    sumaAlm += stock[a][e][p];
                    totalProd[p] += stock[a][e][p];
                }
            }
            if (sumaAlm > maxUnid) { maxUnid = sumaAlm; maxAlm = a; }
        }

        System.out.print("Ver almacen (0-2): ");
        int ver = sc.nextInt();
        for (int e = 0; e < 4; e++) {
            for (int p = 0; p < 5; p++) System.out.print(stock[ver][e][p] + " ");
            System.out.println();
        }

        for (int p = 0; p < 5; p++) {
            System.out.println("Producto " + p + " total: " + totalProd[p]);
            if (totalProd[p] < 10) System.out.println(" -> Alerta: menos de 10 unidades");
        }
        System.out.println("Almacén con más unidades: " + maxAlm);
    }
}