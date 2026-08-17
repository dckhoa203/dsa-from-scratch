package s3.twopointer.movezero;

import java.util.Arrays;

public class MoveZeroShiftRight {

    // When a zero is found, shift every following value left.
    // Time O(n²) worst case - Space O(1)
    public static void moveZeros(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                for (int j = i; j < nums.length - 1; j++) {
                    nums[j] = nums[j + 1];
                }

                nums[nums.length - 1] = 0;
            }
        }
    }

    public static void moveZerosWithTrace(int[] nums) {
        System.out.println("Shift approach: every zero shifts the remaining values.");

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                System.out.println("Zero at index " + i + " -> shift left.");

                for (int j = i; j < nums.length - 1; j++) {
                    nums[j] = nums[j + 1];
                }

                nums[nums.length - 1] = 0;
                System.out.println(Arrays.toString(nums));
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        moveZerosWithTrace(nums);
    }
}
