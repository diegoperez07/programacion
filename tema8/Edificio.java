import java.util.Scanner;

public class Edificio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][][] lux = new double[3][4][2];
        double totalEdificio = 0;

        for (int p = 0; p < 3; p++) {
            System.out.println("--- Planta " + p + " ---");
            for (int h = 0; h < 4; h++) {
                for (int s = 0; s < 2; s++) {
                    lux[p][h][s] = sc.nextDouble();
                    totalEdificio += lux[p][h][s];
                }
                double mediaHab = (lux[p][h][0] + lux[p][h][1]) / 2;
                System.out.println("Hab " + h + " [" + lux[p][h][0] + ", " + lux[p][h][1] + "] Media: " + mediaHab);
                if (mediaHab < 30) System.out.println(" -> Luminosidad inferior a 30");
            }
        }
        System.out.println("Media edificio: " + (totalEdificio / 24));
    }
}