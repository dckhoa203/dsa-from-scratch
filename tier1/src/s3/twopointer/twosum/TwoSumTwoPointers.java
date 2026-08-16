package s3.twopointer.twosum;

import java.util.Arrays;

public class TwoSumTwoPointers {

    // ==========================================
    // sinal: the array is sorted -> two pointer
    // move left -> value increases: sum < target => left++
    // move right -> value decreases: sum > target => right--
    // Time O(2n) = O(n) - Space O(1)
    // ==========================================

    public static int[] twoSum(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {

            int sum = nums[left] + nums[right];

            if (sum == target) {
                return new int[]{left, right};
            }

            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = twoSum(nums, target);

        System.out.println(Arrays.toString(result));
    }
}
