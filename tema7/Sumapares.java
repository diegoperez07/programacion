public class SumaPares {
    public static void main(String[] args) {
        int[] pares = new int[100];
        int suma = 0;
        for (int i = 0; i < 100; i++) {
            pares[i] = (i + 1) * 2;
            suma += pares[i];
        }
        System.out.println("Suma: " + suma);
    }
}