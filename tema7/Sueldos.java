import java.util.Scanner;

public class Sueldos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[30];
        int[] horas = new int[30];

        for (int i = 0; i < 30; i++) {
            System.out.print("Nombre: ");
            nombres[i] = sc.next();
            System.out.print("Horas: ");
            horas[i] = sc.nextInt();
        }

        for (int i = 0; i < 30; i++) {
            System.out.println(nombres[i] + " cobra: " + (horas[i] * 20) + " €");
        }
    }
}