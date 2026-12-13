import java.util.Scanner;

public class Clima {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][][] temp = new double[3][7][1];
        double totalSem = 0, maxGlobal = -999;
        int diaMax = 0;

        for (int c = 0; c < 3; c++) {
            double sumaC = 0, maxC = -999, minC = 999;
            for (int d = 0; d < 7; d++) {
                double t = sc.nextDouble();
                temp[c][d][0] = t;
                sumaC += t;
                totalSem += t;
                if (t > maxC) maxC = t;
                if (t < minC) minC = t;
                if (t > maxGlobal) { maxGlobal = t; diaMax = d; }
            }
            System.out.println("Ciudad " + c + " -> Media: " + (sumaC / 7) + " Max: " + maxC + " Min: " + minC);
        }
        System.out.println("Día más caluroso: Día " + diaMax + " (" + maxGlobal + "º)");
        System.out.println("Media global: " + (totalSem / 21));
    }
}