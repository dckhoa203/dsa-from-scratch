package s3.twopointer.twosum;

import java.util.Arrays;

public class TwoSumNaiveSolution {

    // Two Sum II contract: nums is sorted; return 1-based indexes.
    // Time O(n²) - Space O(1)
    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i + 1, j + 1};
                }
            }
        }

        return new int[]{-1, -1};
    }

    public static int[] twoSumWithTrace(int[] nums, int target) {
        System.out.println("Naive approach: try every pair.");

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                int sum = nums[i] + nums[j];
                System.out.println("Check [" + i + ", " + j + "]: "
                        + nums[i] + " + " + nums[j] + " = " + sum);

                if (sum == target) {
                    System.out.println("Found target. Two Sum II indexes: ["
                            + (i + 1) + ", " + (j + 1) + "]");
                    return new int[]{i + 1, j + 1};
                }
            }
        }

        System.out.println("No pair found.");
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int[] result = twoSumWithTrace(nums, 9);
        System.out.println(Arrays.toString(result));
    }
}
