import java.util.Scanner;

public class divprimos {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        for (int i = 2; i <= n; i++) {
            if (n % i == 0) {
                boolean primo = true;
                for (int j = 2; j < i; j++) if (i % j == 0) primo = false;
                if (primo) System.out.println(i);
            }
        }
    }
}