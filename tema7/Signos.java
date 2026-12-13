import java.util.Arrays;
import java.util.Scanner;

public class Signos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[6]; // Ejemplo con 6 números (positivos y negativos)
        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}