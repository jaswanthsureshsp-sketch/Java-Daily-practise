import java.util.Arrays;


public class Geeks47 {
    public int[] twosum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }

            }
        }
        return new int[]{};
    }


    public static void main(String[] args) {
        Geeks47 gk = new Geeks47();
        int[] nums = {2,7, 11, 15};
        int target = 9;


        int[] result = gk.twosum(nums, target);
        System.out.println(Arrays.toString(result));

    }
}
