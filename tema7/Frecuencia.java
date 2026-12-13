import java.util.Random;

public class Frecuencia {
    public static void main(String[] args) {
        char[] vocales = {'a', 'e', 'i', 'o', 'u'};
        char[] vector = new char[100];
        int[] freq = new int[5];
        Random r = new Random();

        for (int i = 0; i < 100; i++) {
            int pos = r.nextInt(5);
            vector[i] = vocales[pos];
            freq[pos]++;
        }

        for (int i = 0; i < 5; i++) {
            System.out.println(vocales[i] + ": " + freq[i]);
        }
    }
}