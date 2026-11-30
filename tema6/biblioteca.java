public class biblioteca {

    public static int voltea(int n) {
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }
        return rev;
    }

    public static boolean esCapicua(int n) {
        return n == voltea(n);
    }

    public static double potencia(int base, int exponente) {
        return Math.pow(base, exponente);
    }

    public static int digitos(int n) {
        if (n == 0) return 1;
        int cont = 0;
        while (n > 0) {
            cont++;
            n /= 10;
        }
        return cont;
    }

    public static int quitaPorDetras(int n, int numDigitos) {
        for (int i = 0; i < numDigitos; i++) {
            n /= 10;
        }
        return n;
    }

    public static int pegaPorDelante(int n, int digito) {
        return (int) (digito * Math.pow(10, digitos(n)) + n);
    }
}