import java.util.Scanner;

public class Unir {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        int[] b = new int[5];
        int[] c = new int[10];

        for (int i = 0; i < 5; i++) a[i] = sc.nextInt();
        for (int i = 0; i < 5; i++) b[i] = sc.nextInt();

        for (int i = 0; i < 5; i++) {
            c[i] = a[i];
            c[i + 5] = b[i];
        }
        for (int n : c) System.out.println(n);
    }
}