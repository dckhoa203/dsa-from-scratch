package s3.twopointer.twosum;

import java.util.Arrays;

public class TwoSumTwoPointers {

    // nums must be sorted in non-decreasing order.
    // If sum is too small, move left to increase it.
    // If sum is too large, move right to decrease it.
    // Time O(n) - Space O(1)
    public static int[] twoSum(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int sum = nums[left] + nums[right];

            if (sum == target) {
                // Two Sum II requires 1-based indexes.
                return new int[]{left + 1, right + 1};
            }

            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[]{-1, -1};
    }

    public static int[] twoSumWithTrace(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        System.out.println("Two Pointers: nums must be sorted.");

        while (left < right) {
            int sum = nums[left] + nums[right];
            System.out.println("left = " + left + " (" + nums[left] + "), right = "
                    + right + " (" + nums[right] + "), sum = " + sum);

            if (sum == target) {
                System.out.println("Found target. Two Sum II indexes: ["
                        + (left + 1) + ", " + (right + 1) + "]");
                return new int[]{left + 1, right + 1};
            }

            if (sum < target) {
                System.out.println("Sum is too small -> move left rightward.");
                left++;
            } else {
                System.out.println("Sum is too large -> move right leftward.");
                right--;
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
