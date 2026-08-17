package s3.twopointer.movezero;

import java.util.Arrays;

public class MoveZeroSwapBySlowFastPointer {

    // ===================================
    // co the hieu, slow da xet, bat dau tu left = 0
    // Time O(n) - Space O(1)
    // ==================================

    private static void moveZeros(int[] nums) {

        int slow = 0;

        for(int fast = 0; fast < nums.length; fast++){

            if (nums[fast] != 0) {

                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = temp;

                slow++;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};

        moveZeros(nums);

        System.out.println(Arrays.toString(nums));
    }
}
