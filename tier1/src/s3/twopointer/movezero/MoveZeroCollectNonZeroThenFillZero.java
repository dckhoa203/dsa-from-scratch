package s3.twopointer.movezero;

import java.util.Arrays;

public class MoveZeroCollectNonZeroThenFillZero {

    // slow is the next position that should hold a non-zero value.
    // Time O(n) - Space O(1)
    public static void moveZeros(int[] nums) {
        int slow = 0;

        for (int num : nums) {
            if (num != 0) {
                nums[slow++] = num;
            }
        }

        while (slow < nums.length) {
            nums[slow++] = 0;
        }
    }

    public static void moveZerosWithTrace(int[] nums) {
        int slow = 0;
        System.out.println("Write approach: collect non-zero values in place.");

        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != 0) {
                nums[slow++] = nums[fast];
                System.out.println("fast = " + fast + ", write non-zero -> " + Arrays.toString(nums));
            }
        }

        while (slow < nums.length) {
            nums[slow++] = 0;
            System.out.println("Fill trailing zero -> " + Arrays.toString(nums));
        }
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        moveZerosWithTrace(nums);
    }
}
