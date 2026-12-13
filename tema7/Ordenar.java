import java.util.Arrays;
import java.util.Scanner;

public class Ordenar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[10];
        for (int i = 0; i < 10; i++) {
            nums[i] = sc.nextInt();
        }
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}