import java.util.Scanner;

public class Cesar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String texto = sc.nextLine();
        String enc = encriptar(texto);
        System.out.println("Encriptado: " + enc);
        System.out.println("Desencriptado: " + desencriptar(enc));
    }

    public static String encriptar(String s) {
        char[] letras = s.toCharArray();
        for (int i = 0; i < letras.length; i++) letras[i] += 3;
        return new String(letras);
    }

    public static String desencriptar(String s) {
        char[] letras = s.toCharArray();
        for (int i = 0; i < letras.length; i++) letras[i] -= 3;
        return new String(letras);
    }
}