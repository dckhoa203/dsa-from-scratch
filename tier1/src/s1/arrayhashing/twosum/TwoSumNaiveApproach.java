package s1.arrayhashing.twosum;

import java.util.Arrays;

public class TwoSumNaiveApproach {

    public static int[] twoSum(int[] nums, int target) {

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }

        return new int[]{-1, -1};
    }

    public static int[] twoSumWithTrace(int[] nums, int target) {

        System.out.println("Naive approach: try every pair");

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                int sum = nums[i] + nums[j];

                System.out.println(
                        "Check indexes [" + i + ", " + j + "] -> "
                                + nums[i] + " + " + nums[j] + " = " + sum
                );

                if (sum == target) {
                    System.out.println("Found target " + target + " at [" + i + ", " + j + "]");
                    return new int[]{i, j};
                }
            }
        }

        System.out.println("No pair found.");
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {

        int[] nums = {2, 7, 11, 15};

        int target = 9;

        int[] result = twoSumWithTrace(nums, target);

        System.out.println(Arrays.toString(result));
    }
}
