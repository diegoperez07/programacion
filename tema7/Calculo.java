import java.util.Scanner;

public class Calculo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] nums = new double[10];
        for (int i = 0; i < 10; i++) {
            nums[i] = sc.nextDouble();
        }
        double suma = nums[0], resta = nums[0], mult = nums[0], div = nums[0];
        for (int i = 1; i < 10; i++) {
            suma += nums[i];
            resta -= nums[i];
            mult *= nums[i];
            div /= nums[i];
        }
        System.out.println("Suma: " + suma + " | Resta: " + resta + " | Mult: " + mult + " | Div: " + div);
    }