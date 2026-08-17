package s3.twopointer.movezero;

import java.util.Arrays;

public class MoveZeroShiftRight {

    // ==================================
    // NAIVE 2
    // gap zero thi shift toan bo sang phai
    // Time O(n) zero x O(n) shift = O(n2)
    // Space O(1)
    // ====================================

    public static void moveZeros(int[] nums) {

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 0) {

                for (int j = i; j < nums.length -1; j++) {
                    nums[j] = nums[j + 1];
                }

                nums[nums.length - 1] = 0;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = new int[]{0, 1, 0, 3, 12};

        moveZeros(nums);

        System.out.println(Arrays.toString(nums));
    }
}
