import java.util.Scanner;

public class Mayus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String texto = sc.nextLine();
        int cont = 0;
        for (char c : texto.toCharArray()) {
            if (Character.isUpperCase(c)) cont++;
        }
        System.out.println("Mayúsculas: " + cont);
    }
}