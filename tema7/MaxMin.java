import java.util.Scanner;

public class MaxMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[30];
        int[] horas = new int[30];

        for (int i = 0; i < 30; i++) {
            nombres[i] = sc.next();
            horas[i] = sc.nextInt();
        }

        int max = 0, min = 0;
        for (int i = 1; i < 30; i++) {
            if (horas[i] > horas[max]) max = i;
            if (horas[i] < horas[min]) min = i;
        }

        System.out.println("Más gana: " + nombres[max] + " (" + (horas[max] * 20) + " €)");
        System.out.println("Menos gana: " + nombres[min] + " (" + (horas[min] * 20) + " €)");
    }