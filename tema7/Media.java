import java.util.Scanner;

public class Media {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] nums = new double[10];
        double suma = 0;
        for (int i = 0; i < 10; i++) {
            nums[i] = sc.nextDouble();
            suma += nums[i];
        }
        System.out.println("Media: " + (suma / 10));
    }