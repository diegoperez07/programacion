import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] notas = new double[5][4];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) notas[i][j] = sc.nextDouble();
        }

        int mejorAl = 0;
        double maxMedia = -1;
        for (int i = 0; i < 5; i++) {
            double suma = 0;
            for (int j = 0; j < 4; j++) {
                suma += notas[i][j];
                System.out.print(notas[i][j] + "\t");
            }
            double media = suma / 4;
            System.out.println("-> Media: " + media);
            if (media > maxMedia) { maxMedia = media; mejorAl = i; }
        }

        for (int j = 0; j < 4; j++) {
            double suma = 0;
            for (int i = 0; i < 5; i++) suma += notas[i][j];
            System.out.println("Media asignatura " + j + ": " + (suma / 5));
        }
        System.out.println("Mejor alumno: " + mejorAl + " con media " + maxMedia);
    }
}