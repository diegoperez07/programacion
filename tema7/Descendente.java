public class Descendente {
    public static void main(String[] args) {
        int[] nums = new int[100];
        for (int i = 0; i < 100; i++) {
            nums[i] = 100 - i;
            System.out.println(nums[i]);
        }
    }