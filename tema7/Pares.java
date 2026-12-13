public class Pares {
    public static void main(String[] args) {
        int[] pares = new int[50];
        for (int i = 0; i < 50; i++) {
            pares[i] = (i + 1) * 2;
            System.out.println(pares[i]);
        }
    }
}