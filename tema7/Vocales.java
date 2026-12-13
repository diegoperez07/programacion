import java.util.Scanner;

public class Vocales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String texto = sc.nextLine().toLowerCase();
        int cont = 0;
        for (char c : texto.toCharArray()) {
            if ("aeiouáéíóú".indexOf(c) != -1) cont++;
        }
        System.out.println("Vocales: " + cont);
    }
}