package s3.twopointer.movezero;

import java.util.Arrays;

public class MoveZerosNaiveApproach {

    // Collect non-zero values in a new array, then copy it back.
    // Time O(n) - Space O(n)
    public static void moveZeros(int[] nums) {
        int[] result = new int[nums.length];
        int write = 0;

        for (int num : nums) {
            if (num != 0) {
                result[write++] = num;
            }
        }

        System.arraycopy(result, 0, nums, 0, nums.length);
    }

    public static void moveZerosWithTrace(int[] nums) {
        int[] result = new int[nums.length];
        int write = 0;

        System.out.println("Extra-array approach: collect non-zero values.");

        for (int num : nums) {
            if (num != 0) {
                result[write++] = num;
                System.out.println("Keep " + num + " -> result = " + Arrays.toString(result));
            } else {
                System.out.println("Skip zero.");
            }
        }

        System.arraycopy(result, 0, nums, 0, nums.length);
        System.out.println("Copy back -> " + Arrays.toString(nums));
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        moveZerosWithTrace(nums);
    }
}
