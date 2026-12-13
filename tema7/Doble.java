import java.util.Scanner;

public class Doble {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        int[] b = new int[5];
        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
            b[i] = a[i] * 2;
        }
        for (int n : b) System.out.println(n);
    }
}