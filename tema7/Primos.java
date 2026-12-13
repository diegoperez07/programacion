public class Primos {
    public static void main(String[] args) {
        int[] primos = new int[25];
        int pos = 0;
        for (int i = 2; i <= 100; i++) {
            if (esPrimo(i)) {
                primos[pos] = i;
                System.out.println(primos[pos]);
                pos++;
            }
        }
    }

    public static boolean esPrimo(int n) {
        for (int i = 2; i < n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }