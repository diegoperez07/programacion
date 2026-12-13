import java.util.Arrays;
import java.util.Scanner;

public class DobleOrden {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        int[] b = new int[5];
        int[] c = new int[10];

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
            b[i] = a[i] * 2;
            c[i] = a[i];
            c[i + 5] = b[i];
        }
        Arrays.sort(c);
        System.out.println(Arrays.toString(c));
    }
}