import java.util.Scanner;

public class Buscar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[20];
        for (int i = 0; i < 20; i++) nums[i] = i + 1;

        System.out.print("Número a buscar: ");
        int obj = sc.nextInt();
        boolean encontrado = false;

        for (int i = 0; i < 20; i++) {
            if (nums[i] == obj) {
                System.out.println("Encontrado en posición " + i);
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("No está en el array.");
    }
}